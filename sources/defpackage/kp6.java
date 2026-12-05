package defpackage;

import java.util.regex.Pattern;
public final class kp6 extends yt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final jn6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? jn6Var = new jn6();
        jn6Var.g = zt2.m(1, 1, a);
        return jn6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
