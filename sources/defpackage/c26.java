package defpackage;

import java.util.regex.Pattern;
public abstract class c26 {
    public yy6 a;
    public ew6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        yy6 yy6Var = this.a;
        yy6Var.g = this.d;
        String c = yy6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public ew6 b() {
        String a = a(md0.e);
        if (a != null) {
            String n = sw2.n(1, 1, a);
            gy5 gy5Var = new gy5("mailto:".concat(n), null, (byte) 1);
            gy5Var.b(new fod(n));
            return gy5Var;
        }
        String a2 = a(md0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = sw2.n(1, 1, a2);
        gy5 gy5Var2 = new gy5(n2, null, (byte) 1);
        gy5Var2.b(new fod(n2));
        return gy5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        yy6 yy6Var = this.a;
        yy6Var.g = this.d;
        yy6Var.c(yy6.k);
        this.d = this.a.g;
    }

    public final fod e(String str) {
        this.a.getClass();
        return new fod(str);
    }
}
