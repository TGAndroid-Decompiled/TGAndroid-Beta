package defpackage;

import java.util.regex.Pattern;
public final class oy5 extends et5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final an6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? an6Var = new an6();
        an6Var.g = os2.n(2, 2, a);
        return an6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
