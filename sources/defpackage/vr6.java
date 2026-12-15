package defpackage;

import java.util.regex.Pattern;
public final class vr6 extends iw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final up6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? up6Var = new up6();
        up6Var.g = zu2.l(1, 1, a);
        return up6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
