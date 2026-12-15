package defpackage;

import java.util.regex.Pattern;
public final class l16 extends iw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final up6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? up6Var = new up6();
        up6Var.g = zu2.l(2, 2, a);
        return up6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
