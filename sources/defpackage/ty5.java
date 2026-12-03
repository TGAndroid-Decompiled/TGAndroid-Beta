package defpackage;

import java.util.regex.Pattern;
public final class ty5 extends rt5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final zm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? zm6Var = new zm6();
        zm6Var.g = zt2.m(2, 2, a);
        return zm6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
