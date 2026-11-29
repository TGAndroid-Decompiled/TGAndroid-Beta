package defpackage;

import java.util.regex.Pattern;
public final class rw5 extends rr5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final yk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? yk6Var = new yk6();
        yk6Var.g = ht2.n(2, 2, a);
        return yk6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
