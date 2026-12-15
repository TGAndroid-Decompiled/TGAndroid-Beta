package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class v4a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public v4a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static v4a a() {
        ArrayList b = b();
        if (b.isEmpty()) {
            return new v4a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=");
        }
        return (v4a) b.get(Utilities.j(doa.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(fi6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(fi6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(fi6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(fi6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new v4a(c, c2, c3));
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
