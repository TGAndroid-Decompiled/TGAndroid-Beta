package defpackage;

import java.util.regex.Pattern;
public abstract class k26 {
    public fz6 a;
    public lw6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        fz6 fz6Var = this.a;
        fz6Var.g = this.d;
        String c = fz6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public lw6 b() {
        String a = a(od0.e);
        if (a != null) {
            String n = ax2.n(1, 1, a);
            py5 py5Var = new py5("mailto:".concat(n), null, (byte) 1);
            py5Var.b(new a5c(n));
            return py5Var;
        }
        String a2 = a(od0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = ax2.n(1, 1, a2);
        py5 py5Var2 = new py5(n2, null, (byte) 1);
        py5Var2.b(new a5c(n2));
        return py5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        fz6 fz6Var = this.a;
        fz6Var.g = this.d;
        fz6Var.c(fz6.k);
        this.d = this.a.g;
    }

    public final a5c e(String str) {
        this.a.getClass();
        return new a5c(str);
    }
}
