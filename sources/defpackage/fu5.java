package defpackage;

import java.util.regex.Pattern;
public abstract class fu5 {
    public wp6 a;
    public pn6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        wp6 wp6Var = this.a;
        wp6Var.g = this.d;
        String c = wp6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public pn6 b() {
        String a = a(xb0.e);
        if (a != null) {
            String m = gu2.m(1, 1, a);
            nq5 nq5Var = new nq5("mailto:".concat(m), null, (byte) 1);
            nq5Var.b(new isb(m));
            return nq5Var;
        }
        String a2 = a(xb0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = gu2.m(1, 1, a2);
        nq5 nq5Var2 = new nq5(m2, null, (byte) 1);
        nq5Var2.b(new isb(m2));
        return nq5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        wp6 wp6Var = this.a;
        wp6Var.g = this.d;
        wp6Var.c(wp6.k);
        this.d = this.a.g;
    }

    public final isb e(String str) {
        this.a.getClass();
        return new isb(str);
    }
}
