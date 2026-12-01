package defpackage;

import java.util.regex.Pattern;
public final class fo6 extends vs5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final em6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? em6Var = new em6();
        em6Var.g = et2.m(1, 1, a);
        return em6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
