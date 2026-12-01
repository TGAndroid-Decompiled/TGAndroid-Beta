package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class s0a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public s0a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static s0a a() {
        ArrayList b = b();
        if (b.isEmpty()) {
            return new s0a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=");
        }
        return (s0a) b.get(Utilities.j(sja.m0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(ue6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(ue6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(ue6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(ue6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new s0a(c, c2, c3));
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
