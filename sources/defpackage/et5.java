package defpackage;

import java.util.regex.Pattern;
public abstract class et5 {
    public mp6 a;
    public an6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        mp6 mp6Var = this.a;
        mp6Var.g = this.d;
        String c = mp6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public an6 b() {
        String a = a(rc0.e);
        if (a != null) {
            String n = os2.n(1, 1, a);
            mp5 mp5Var = new mp5("mailto:".concat(n), null, (byte) 1);
            mp5Var.b(new pre(n));
            return mp5Var;
        }
        String a2 = a(rc0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = os2.n(1, 1, a2);
        mp5 mp5Var2 = new mp5(n2, null, (byte) 1);
        mp5Var2.b(new pre(n2));
        return mp5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        mp6 mp6Var = this.a;
        mp6Var.g = this.d;
        mp6Var.c(mp6.k);
        this.d = this.a.g;
    }

    public final pre e(String str) {
        this.a.getClass();
        return new pre(str);
    }
}
