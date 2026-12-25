package defpackage;

import java.util.regex.Pattern;
public final class v76 extends g26 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final iw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? iw6Var = new iw6();
        iw6Var.g = yw2.n(2, 2, a);
        return iw6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
