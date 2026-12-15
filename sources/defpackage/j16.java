package defpackage;

import java.util.regex.Pattern;
public final class j16 extends gw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final sp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? sp6Var = new sp6();
        sp6Var.g = zu2.l(2, 2, a);
        return sp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
