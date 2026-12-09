package defpackage;

import java.util.regex.Pattern;
public final class m06 extends jv5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final vo6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? vo6Var = new vo6();
        vo6Var.g = lu2.m(2, 2, a);
        return vo6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
