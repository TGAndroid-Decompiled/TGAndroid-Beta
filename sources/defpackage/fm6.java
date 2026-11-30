package defpackage;

import java.util.regex.Pattern;
public final class fm6 extends vq5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final dk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? dk6Var = new dk6();
        dk6Var.g = ks2.n(1, 1, a);
        return dk6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
