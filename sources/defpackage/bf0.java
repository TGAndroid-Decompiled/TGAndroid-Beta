package defpackage;

import java.util.regex.Pattern;
public final class bf0 extends rr5 {
    public static final Pattern e = Pattern.compile("`+");
    public static final Pattern f = Pattern.compile("^`+");

    @Override
    public final yk6 b() {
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
        fl2 fl2Var = new fl2((byte) 0);
        String replace = this.c.substring(i, this.d - a2.length()).replace('\n', ' ');
        if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
            int length = replace.length();
            if (qye.b(' ', replace, 0, length) != length) {
                replace = ht2.n(1, 1, replace);
            }
        }
        fl2Var.h = replace;
        return fl2Var;
    }

    @Override
    public final char c() {
        return '`';
    }
}
