package defpackage;

import java.util.regex.Pattern;
public final class tf0 extends et5 {
    public static final Pattern e = Pattern.compile("`+");
    public static final Pattern f = Pattern.compile("^`+");

    @Override
    public final an6 b() {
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
        fk2 fk2Var = new fk2((byte) 0);
        String replace = this.c.substring(i, this.d - a2.length()).replace('\n', ' ');
        if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
            int length = replace.length();
            if (z5i.b(' ', replace, 0, length) != length) {
                replace = os2.n(1, 1, replace);
            }
        }
        fk2Var.h = replace;
        return fk2Var;
    }

    @Override
    public final char c() {
        return '`';
    }
}
