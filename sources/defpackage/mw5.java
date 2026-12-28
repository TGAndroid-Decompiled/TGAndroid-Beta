package defpackage;

import java.util.regex.Pattern;
public abstract class mw5 {
    public as6 a;
    public wp6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        as6 as6Var = this.a;
        as6Var.g = this.d;
        String c = as6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public wp6 b() {
        String a = a(wc0.e);
        if (a != null) {
            String n = du2.n(1, 1, a);
            rs5 rs5Var = new rs5("mailto:".concat(n), null, (byte) 1);
            rs5Var.b(new rfe(n));
            return rs5Var;
        }
        String a2 = a(wc0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = du2.n(1, 1, a2);
        rs5 rs5Var2 = new rs5(n2, null, (byte) 1);
        rs5Var2.b(new rfe(n2));
        return rs5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        as6 as6Var = this.a;
        as6Var.g = this.d;
        as6Var.c(as6.k);
        this.d = this.a.g;
    }

    public final rfe e(String str) {
        this.a.getClass();
        return new rfe(str);
    }
}
