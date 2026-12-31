package defpackage;

import java.util.regex.Pattern;
public final class gp6 extends et5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final an6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? an6Var = new an6();
        an6Var.g = os2.n(1, 1, a);
        return an6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
