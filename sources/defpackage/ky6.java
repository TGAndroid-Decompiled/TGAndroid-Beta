package defpackage;

import java.util.regex.Pattern;
public final class ky6 extends g26 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final iw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? iw6Var = new iw6();
        iw6Var.g = yw2.n(1, 1, a);
        return iw6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
