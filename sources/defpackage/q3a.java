package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class q3a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public q3a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static q3a a() {
        ArrayList b = b();
        if (b.isEmpty()) {
            return new q3a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=");
        }
        return (q3a) b.get(Utilities.j(uma.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(jh6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(jh6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(jh6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(jh6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new q3a(c, c2, c3));
                i++;
            }
        }
        return d;
    }

    public static String c(String str) {
        if (!str.startsWith("LOC_ERR") && !"reserved".equals(str)) {
            return str;
        }
        return null;
    }
}
