package tp8.main;

import tp8.interfaces.*;
import tp8.excepciones.*;
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Interfaces ---
        Cliente cliente = new Cliente("Karen");
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Laptop", 1200));
        pedido.agregarProducto(new Producto("Mouse", 25));

        System.out.println("Total pedido: $" + pedido.calcularTotal());
        pedido.cambiarEstado("Enviado");

        // --- Excepciones ---
        // División segura
        try {
            System.out.print("Numerador: ");
            int a = sc.nextInt();
            System.out.print("Divisor: ");
            int b = sc.nextInt();
            System.out.println("Resultado: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: División por cero.");
        }

        // Conversión a número
        sc.nextLine();
        try {
            System.out.print("Ingrese un número: ");
            int n = Integer.parseInt(sc.nextLine());
            System.out.println("Número: " + n);
        } catch (NumberFormatException e) {
            System.out.println("Error: No es un número válido.");
        }

        // Excepción personalizada
        try {
            System.out.print("Ingrese su edad: ");
            int edad = sc.nextInt();
            if (edad < 0 || edad > 120) throw new EdadInvalidaException("Edad inválida: " + edad);
            System.out.println("Edad válida: " + edad);
        } catch (EdadInvalidaException e) {
            System.out.println(e.getMessage());
        }

        // Lectura de archivo con try-with-resources
        try (BufferedReader br = new BufferedReader(new FileReader("archivo.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) System.out.println(linea);
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo.");
        }
    }
}
