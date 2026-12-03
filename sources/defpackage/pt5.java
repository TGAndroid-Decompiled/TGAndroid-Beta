package defpackage;

import java.util.regex.Pattern;
public abstract class pt5 {
    public ep6 a;
    public xm6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        ep6 ep6Var = this.a;
        ep6Var.g = this.d;
        String c = ep6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public xm6 b() {
        String a = a(rb0.e);
        if (a != null) {
            String n = wt2.n(1, 1, a);
            xp5 xp5Var = new xp5("mailto:".concat(n), null, (byte) 1);
            xp5Var.b(new nqb(n));
            return xp5Var;
        }
        String a2 = a(rb0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = wt2.n(1, 1, a2);
        xp5 xp5Var2 = new xp5(n2, null, (byte) 1);
        xp5Var2.b(new nqb(n2));
        return xp5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        ep6 ep6Var = this.a;
        ep6Var.g = this.d;
        ep6Var.c(ep6.k);
        this.d = this.a.g;
    }

    public final nqb e(String str) {
        this.a.getClass();
        return new nqb(str);
    }
}
