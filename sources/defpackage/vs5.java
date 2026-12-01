package defpackage;

import java.util.regex.Pattern;
public abstract class vs5 {
    public lo6 a;
    public em6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        lo6 lo6Var = this.a;
        lo6Var.g = this.d;
        String c = lo6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public em6 b() {
        String a = a(eb0.e);
        if (a != null) {
            String m = et2.m(1, 1, a);
            dp5 dp5Var = new dp5("mailto:".concat(m), null, (byte) 1);
            dp5Var.b(new vpb(m));
            return dp5Var;
        }
        String a2 = a(eb0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = et2.m(1, 1, a2);
        dp5 dp5Var2 = new dp5(m2, null, (byte) 1);
        dp5Var2.b(new vpb(m2));
        return dp5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        lo6 lo6Var = this.a;
        lo6Var.g = this.d;
        lo6Var.c(lo6.k);
        this.d = this.a.g;
    }

    public final vpb e(String str) {
        this.a.getClass();
        return new vpb(str);
    }
}
