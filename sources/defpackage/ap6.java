package defpackage;

import java.util.regex.Pattern;
public final class ap6 extends rt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final zm6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? zm6Var = new zm6();
        zm6Var.g = zt2.m(1, 1, a);
        return zm6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
