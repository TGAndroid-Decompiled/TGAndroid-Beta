package defpackage;

import java.util.regex.Pattern;
public final class tr6 extends gw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final sp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? sp6Var = new sp6();
        sp6Var.g = zu2.l(1, 1, a);
        return sp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
