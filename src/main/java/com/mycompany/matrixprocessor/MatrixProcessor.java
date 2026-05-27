/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrixprocessor;
import java.util.Scanner;
/**
 *
 * @author Elia
 */

public class MatrixProcessor {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Crear matrices 3x3
        double[][] matrizA = new double[3][3];
        double[][] matrizB = new double[3][3];

        // Llenar matriz A
        System.out.println("=== INGRESE LOS DATOS DE LA MATRIZ A ===");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                matrizA[i][j] = entrada.nextDouble();
            }
        }

        // Llenar matriz B
        System.out.println("\n=== INGRESE LOS DATOS DE LA MATRIZ B ===");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("B[" + i + "][" + j + "] = ");
                matrizB[i][j] = entrada.nextDouble();
            }
        }

        // Mostrar matrices ingresadas
        System.out.println("\n--- MATRIZ A ---");
        imprimir(matrizA);

        System.out.println("\n--- MATRIZ B ---");
        imprimir(matrizB);

        // SUMA
        double[][] suma = sumar(matrizA, matrizB);
        System.out.println("\n--- RESULTADO DE LA SUMA ---");
        imprimir(suma);

        // RESTA
        double[][] resta = restar(matrizA, matrizB);
        System.out.println("\n--- RESULTADO DE LA RESTA ---");
        imprimir(resta);

        // MULTIPLICACIÓN
        double[][] multiplicacion = multiplicar(matrizA, matrizB);
        System.out.println("\n--- RESULTADO DE LA MULTIPLICACIÓN ---");
        imprimir(multiplicacion);

    }

    
    public static double[][] sumar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] res = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                res[i][j] = a[i][j] + b[i][j];
            }
        }

        return res;
    }

    
    public static double[][] restar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] res = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                res[i][j] = a[i][j] - b[i][j];
            }
        }

        return res;
    }

    
    public static double[][] multiplicar(double[][] a, double[][] b) {

        int filasA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;

        double[][] res = new double[filasA][colsB];

        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < colsB; j++) {

                double acumulador = 0;

                for (int k = 0; k < colsA; k++) {
                    acumulador += a[i][k] * b[k][j];
                }

                res[i][j] = acumulador;
            }
        }

        return res;
    }

    /**
     * Método para imprimir matrices
     */
    public static void imprimir(double[][] matriz) {

        for (double[] fila : matriz) {

            System.out.print("[ ");

            for (double valor : fila) {
                System.out.print(valor + " ");
            }

            System.out.println("]");
        }
    }
}
