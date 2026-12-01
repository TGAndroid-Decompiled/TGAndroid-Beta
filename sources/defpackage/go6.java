package defpackage;

import java.util.regex.Pattern;
public final class go6 extends ws5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final fm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? fm6Var = new fm6();
        fm6Var.g = et2.m(1, 1, a);
        return fm6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
