package defpackage;

import java.util.regex.Pattern;
public final class iz5 extends fu5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final pn6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? pn6Var = new pn6();
        pn6Var.g = gu2.m(2, 2, a);
        return pn6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
