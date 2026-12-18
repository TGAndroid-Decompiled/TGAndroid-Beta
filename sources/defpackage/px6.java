package defpackage;

import java.util.regex.Pattern;
public final class px6 extends d16 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final bv6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? bv6Var = new bv6();
        bv6Var.g = xv2.n(1, 1, a);
        return bv6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
