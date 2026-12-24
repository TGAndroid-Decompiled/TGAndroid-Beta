package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class t81 {
    public static final String c;
    public static final Set d;
    public static final t81 e;
    public static final t81 f;
    public final String a;
    public final String b;

    static {
        String a = vnf.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = vnf.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = vnf.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new ra4("proto"), new ra4("json"))));
        e = new t81(a, null);
        f = new t81(a2, a3);
    }

    public t81(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static t81 a(byte[] bArr) {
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
                    return new t81(str3, str2);
                }
                wo6.j("Missing endpoint in CCTDestination extras");
                return null;
            }
            wo6.j("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        wo6.j("Version marker missing from extras");
        return null;
    }
}
