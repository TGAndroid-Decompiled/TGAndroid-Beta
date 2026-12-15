package defpackage;

import java.util.regex.Pattern;
public final class qr6 extends dw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final pp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? pp6Var = new pp6();
        pp6Var.g = zu2.l(1, 1, a);
        return pp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
