import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CaesarEncoding {

    static Scanner in;

    static void printMenu() {
        System.out.println("0 exit");
        System.out.println("1 encode");
        System.out.println("2 decode");
    }
    static void main() {
        System.out.println("hello");
        in = new Scanner(System.in);
        boolean done = false;
        while (!done) {
            printMenu();
            try {
                int option = in.nextInt();
                in.nextLine();
                switch (option) {
                    case 0:
                        done = true;
                        break;
                    case 1:
                        option1encode();
                        break;
                    case 2:
                        option2decode();
                        break;
                    default:
                        System.out.println("wrong option");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("enter a number");
                in.nextLine();
            }
        }
    }

    private static void option2decode() {
        System.out.print("input file: ");
        String inputFile = in.nextLine();

        System.out.print("output file: ");
        String outputFile = in.nextLine();

        System.out.print("shift: ");
        while (!in.hasNextInt()) {
            in.nextLine();
            System.out.print("shift: ");
        }
        int shift = in.nextInt();

        try {
            caesarEncode(inputFile, outputFile, -shift);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    private static void option1encode() {
        System.out.print("input file: ");
        String inputFile = in.nextLine();

        System.out.print("output file: ");
        String outputFile = in.nextLine();

        System.out.print("shift: ");
        while (!in.hasNextInt()) {
            in.nextLine();
            System.out.print("shift: ");
        }
        int shift = in.nextInt();

        try {
            caesarEncode(inputFile, outputFile, shift);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    private static void caesarEncode(String inputFile,
                                     String outputFile, int shift) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(inputFile));
             BufferedWriter writer = Files.newBufferedWriter(Path.of(outputFile))) {
            int ch;
            ch = reader.read();
            while (ch != -1) {
                writer.write(encrypt(ch, shift));
                ch = reader.read();
            }
        }
    }

    // 3 sec
    // - 10 sec?
    // 3 + 60 - 10 = 63 - 10 = 53
    private static int encrypt(int ch, int shift) {
        if (Character.isLetter(ch)) {
            int base = Character.isLowerCase(ch) ? 'a' : 'A';
            return (ch - base + shift + 26) % 26 + base;
        } else
            return ch;
    }
}
