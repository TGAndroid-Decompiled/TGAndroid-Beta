package defpackage;

import java.util.regex.Pattern;
public final class ry5 extends pt5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final xm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? xm6Var = new xm6();
        xm6Var.g = wt2.n(2, 2, a);
        return xm6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
