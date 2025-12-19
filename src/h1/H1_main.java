package h1;

public class H1_main {

    public static void main(String[] args) {

        PrioListe liste = new PrioListe();

        Patient A = new Patient("A", 1);
        Patient B = new Patient("B", 10);
        Patient C = new Patient("C", 5);

        liste.addPatient(A);
        liste.addPatient(B);
        liste.addPatient(C);

        System.out.println(liste);
        
        Patient D = new Patient("D", 7);
        liste.addPatient(D);

        System.out.println(liste);
        
        Patient next = liste.getNextPatient();
        System.out.println("Next: " + next);
        System.out.println(liste);
        
        System.out.println("Position of D: " + liste.getPosition(D));
        
    }
}

