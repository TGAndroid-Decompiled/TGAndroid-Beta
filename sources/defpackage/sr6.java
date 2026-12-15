package defpackage;

import java.util.regex.Pattern;
public final class sr6 extends fw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final rp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? rp6Var = new rp6();
        rp6Var.g = zu2.l(1, 1, a);
        return rp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
