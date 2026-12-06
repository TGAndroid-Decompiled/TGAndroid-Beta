package defpackage;

import java.util.regex.Pattern;
public final class ef0 extends fu5 {
    public static final Pattern e = Pattern.compile("`+");
    public static final Pattern f = Pattern.compile("^`+");

    @Override
    public final pn6 b() {
        String a;
        String a2 = a(f);
        if (a2 == null) {
            return null;
        }
        int i = this.d;
        do {
            a = a(e);
            if (a == null) {
                this.d = i;
                return e(a2);
            }
        } while (!a.equals(a2));
        sl2 sl2Var = new sl2((byte) 0);
        String replace = this.c.substring(i, this.d - a2.length()).replace('\n', ' ');
        if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
            int length = replace.length();
            if (z3f.b(' ', replace, 0, length) != length) {
                replace = gu2.m(1, 1, replace);
            }
        }
        sl2Var.h = replace;
        return sl2Var;
    }

    @Override
    public final char c() {
        return '`';
    }
}
