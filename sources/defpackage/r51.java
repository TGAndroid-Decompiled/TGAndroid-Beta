package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class r51 {
    public static final String c;
    public static final Set d;
    public static final r51 e;
    public static final r51 f;
    public final String a;
    public final String b;

    static {
        String a = v3f.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = v3f.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = v3f.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new z34("proto"), new z34("json"))));
        e = new r51(a, null);
        f = new r51(a2, a3);
    }

    public r51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static r51 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        String str2 = null;
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split("\\Q\\\\E", 2);
            if (split.length == 2) {
                String str3 = split[0];
                if (!str3.isEmpty()) {
                    String str4 = split[1];
                    if (!str4.isEmpty()) {
                        str2 = str4;
                    }
                    return new r51(str3, str2);
                }
                wd6.i("Missing endpoint in CCTDestination extras");
                return null;
            }
            wd6.i("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        wd6.i("Version marker missing from extras");
        return null;
    }
}
