package defpackage;

import java.util.regex.Pattern;
public final class q76 extends c26 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final ew6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? ew6Var = new ew6();
        ew6Var.g = sw2.n(2, 2, a);
        return ew6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
