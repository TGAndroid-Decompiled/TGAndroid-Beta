package defpackage;

import java.util.regex.Pattern;
public final class be0 extends zr5 {
    public static final Pattern e = Pattern.compile("`+");
    public static final Pattern f = Pattern.compile("^`+");

    @Override
    public final hl6 b() {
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
        hk2 hk2Var = new hk2((byte) 0);
        String replace = this.c.substring(i, this.d - a2.length()).replace('\n', ' ');
        if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
            int length = replace.length();
            if (yze.b(' ', replace, 0, length) != length) {
                replace = ls2.m(1, 1, replace);
            }
        }
        hk2Var.h = replace;
        return hk2Var;
    }

    @Override
    public final char c() {
        return '`';
    }
}
