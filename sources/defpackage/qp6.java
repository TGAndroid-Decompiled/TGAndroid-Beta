package defpackage;

import java.util.regex.Pattern;
public final class qp6 extends fu5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final pn6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? pn6Var = new pn6();
        pn6Var.g = gu2.m(1, 1, a);
        return pn6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
