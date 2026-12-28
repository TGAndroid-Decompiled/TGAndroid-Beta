package defpackage;

import java.util.regex.Pattern;
public final class ur6 extends mw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final wp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? wp6Var = new wp6();
        wp6Var.g = du2.n(1, 1, a);
        return wp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
