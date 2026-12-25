package defpackage;

import java.util.regex.Pattern;
public abstract class g26 {
    public qy6 a;
    public iw6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        qy6 qy6Var = this.a;
        qy6Var.g = this.d;
        String c = qy6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public iw6 b() {
        String a = a(od0.e);
        if (a != null) {
            String n = yw2.n(1, 1, a);
            ly5 ly5Var = new ly5("mailto:".concat(n), null, (byte) 1);
            ly5Var.b(new u3c(n));
            return ly5Var;
        }
        String a2 = a(od0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = yw2.n(1, 1, a2);
        ly5 ly5Var2 = new ly5(n2, null, (byte) 1);
        ly5Var2.b(new u3c(n2));
        return ly5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        qy6 qy6Var = this.a;
        qy6Var.g = this.d;
        qy6Var.c(qy6.k);
        this.d = this.a.g;
    }

    public final u3c e(String str) {
        this.a.getClass();
        return new u3c(str);
    }
}
