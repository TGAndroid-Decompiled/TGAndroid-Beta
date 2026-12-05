package defpackage;

import java.util.regex.Pattern;
public final class dz5 extends yt5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override
    public final jn6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? jn6Var = new jn6();
        jn6Var.g = zt2.m(2, 2, a);
        return jn6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
