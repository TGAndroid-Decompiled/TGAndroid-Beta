package defpackage;

import java.util.regex.Pattern;
public final class q66 extends d16 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final bv6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? bv6Var = new bv6();
        bv6Var.g = xv2.n(2, 2, a);
        return bv6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
