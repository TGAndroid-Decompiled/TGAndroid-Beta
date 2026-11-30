package defpackage;

import java.util.regex.Pattern;
public final class be0 extends vq5 {
    public static final Pattern e = Pattern.compile("`+");
    public static final Pattern f = Pattern.compile("^`+");

    @Override
    public final dk6 b() {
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
        gk2 gk2Var = new gk2((byte) 0);
        String replace = this.c.substring(i, this.d - a2.length()).replace('\n', ' ');
        if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
            int length = replace.length();
            if (eye.b(' ', replace, 0, length) != length) {
                replace = ks2.n(1, 1, replace);
            }
        }
        gk2Var.h = replace;
        return gk2Var;
    }

    @Override
    public final char c() {
        return '`';
    }
}
