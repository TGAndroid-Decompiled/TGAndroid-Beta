package defpackage;

import java.util.regex.Pattern;
public final class k06 extends iv5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final uo6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? uo6Var = new uo6();
        uo6Var.g = ku2.m(2, 2, a);
        return uo6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
