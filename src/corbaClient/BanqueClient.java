package corbaClient;
import corbaBanque.*;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;
import java.util.Scanner;
public class BanqueClient {
    public static void main(String[] args) {
        try {
            Properties props = new Properties();
            props.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            props.put(Context.PROVIDER_URL, "iiop://localhost:900");
            Context ctx = new InitialContext(props);
            IBanqueRemote banque = IBanqueRemoteHelper.narrow((org.omg.CORBA.Object) ctx.lookup("BanqueService"));
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("\n1-Créer compte\n2-Verser\n3-Retirer\n4-Consulter compte\n5-Lister comptes\n6-Conversion Euro->DT\n0-Quitter");
                System.out.print("Choisissez une option : ");
                int choix = sc.nextInt();
                switch (choix) {
                    case 1:
                        System.out.print("Code compte : ");
                        int codeC = sc.nextInt();
                        System.out.print("Solde initial : ");
                        float solde = sc.nextFloat();
                        Compte c = new Compte();
                        c.code = codeC;
                        c.solde = solde;
                        banque.creerCompte(c);
                        break;
                    case 2:
                        System.out.print("Code compte : ");
                        int codeV = sc.nextInt();
                        System.out.print("Montant à verser : ");
                        float mtV = sc.nextFloat();
                        banque.verser(mtV, codeV);
                        break;
                    case 3:
                        System.out.print("Code compte : ");
                        int codeR = sc.nextInt();
                        System.out.print("Montant à retirer : ");
                        float mtR = sc.nextFloat();
                        banque.retirer(mtR, codeR);
                        break;
                    case 4:
                        System.out.print("Code compte : ");
                        int codeG = sc.nextInt();
                        Compte res = banque.getCompte(codeG);
                        System.out.println("Solde du compte : " + res.solde);
                        break;
                    case 5:
                        Compte[] comptes = banque.getComptes();
                        System.out.println("Liste des comptes :");
                        for (Compte compte : comptes)
                            System.out.println("Code: " + compte.code + " | Solde: " + compte.solde);
                        break;
                    case 6:
                        System.out.print("Montant en Euro : ");
                        float euro = sc.nextFloat();
                        double dt = banque.conversion(euro);
                        System.out.println(euro + "€ = " + dt + " DT");
                        break;
                    case 0:
                        System.out.println("Fin du programme.");
                        return;
                    default:
                        System.out.println("Option invalide.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
