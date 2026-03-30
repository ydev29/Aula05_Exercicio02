// Nome: Yuri Gabriel Carajá de Assunção
// Matrícula: 1261944881

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Lado A:");
        int ladoa = scanner.nextInt();

        System.out.print("Lado B:");
        int ladob = scanner.nextInt();

        System.out.print("Lado C:");
        int ladoc = scanner.nextInt();

        if (ladoa == ladob && ladob == ladoc) {
            System.out.println("Triângulo Equilátero");
        } else if (ladoa == ladob || ladob == ladoc || ladoa == ladoc) {
            System.out.println("Triângulo Isósceles");

        } else {
            System.out.println("Triângulo Escaleno");
        }

        scanner.close();
    }

}