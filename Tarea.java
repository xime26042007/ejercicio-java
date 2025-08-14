import java.util.ArrayList;
import java.util.Scanner;

class Main {

    public static Banca seleccionarBanca(ArrayList<Banca> bancas) {
        for (int i = 0; i < bancas.size(); i++) {
            System.out.println(i + 1 + ". " + bancas.get(i).numeroCuenta);
        }

        System.out.println("Seleccione una cuenta bancaria por su número: ");
        Scanner scanner = new Scanner(System.in);
        int seleccion = scanner.nextInt();

        return bancas.get(seleccion - 1);
    }

    public static void main(String[] args) {
        Banca cuenta1 = new Banca("123456789", "Juan Perez", 1500.75);
        Banca cuenta2 = new Banca("987654321", "Maria Lopez", 2500.00);
        Banca cuenta3 = new Banca("456789123", "Carlos Sanchez", 300.50);
        Banca cuenta4 = new Banca("321654987", "Ana Gomez", 1200.00);
        Banca cuenta5 = new Banca("654987321", "Luis Martinez", 5000.00);
        ArrayList<Banca> bancas = new ArrayList<>();
        bancas.add(cuenta1);
        bancas.add(cuenta2);
        bancas.add(cuenta3);
        bancas.add(cuenta4);
        bancas.add(cuenta5);

        Banca seleccionada = seleccionarBanca(bancas);

        System.out.println("Cuenta seleccionada: " + seleccionada.titular);
    }
}

final class Banca {
    String numeroCuenta;
    String titular;
    double saldo;

    Banca(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo =saldo;
    }
}
