package defpackage;

import java.util.regex.Pattern;
public final class i16 extends fw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final rp6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? rp6Var = new rp6();
        rp6Var.g = zu2.l(2, 2, a);
        return rp6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
