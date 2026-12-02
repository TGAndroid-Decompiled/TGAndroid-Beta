package defpackage;

import java.util.regex.Pattern;
public abstract class qt5 {
    public fp6 a;
    public ym6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        fp6 fp6Var = this.a;
        fp6Var.g = this.d;
        String c = fp6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public ym6 b() {
        String a = a(rb0.e);
        if (a != null) {
            String n = wt2.n(1, 1, a);
            yp5 yp5Var = new yp5("mailto:".concat(n), null, (byte) 1);
            yp5Var.b(new oqb(n));
            return yp5Var;
        }
        String a2 = a(rb0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = wt2.n(1, 1, a2);
        yp5 yp5Var2 = new yp5(n2, null, (byte) 1);
        yp5Var2.b(new oqb(n2));
        return yp5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        fp6 fp6Var = this.a;
        fp6Var.g = this.d;
        fp6Var.c(fp6.k);
        this.d = this.a.g;
    }

    public final oqb e(String str) {
        this.a.getClass();
        return new oqb(str);
    }
}
