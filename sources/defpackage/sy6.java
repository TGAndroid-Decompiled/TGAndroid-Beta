package defpackage;

import java.util.regex.Pattern;
public final class sy6 extends c26 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final ew6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? ew6Var = new ew6();
        ew6Var.g = sw2.n(1, 1, a);
        return ew6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
