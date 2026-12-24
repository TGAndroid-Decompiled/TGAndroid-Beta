package defpackage;

import java.util.regex.Pattern;
public abstract class sw5 {
    public dt6 a;
    public jq6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        dt6 dt6Var = this.a;
        dt6Var.g = this.d;
        String c = dt6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public jq6 b() {
        String a = a(dc0.e);
        if (a != null) {
            String l = xu2.l(1, 1, a);
            bt5 bt5Var = new bt5("mailto:".concat(l), null, (byte) 1);
            bt5Var.b(new exb(l));
            return bt5Var;
        }
        String a2 = a(dc0.f);
        if (a2 == null) {
            return null;
        }
        String l2 = xu2.l(1, 1, a2);
        bt5 bt5Var2 = new bt5(l2, null, (byte) 1);
        bt5Var2.b(new exb(l2));
        return bt5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        dt6 dt6Var = this.a;
        dt6Var.g = this.d;
        dt6Var.c(dt6.k);
        this.d = this.a.g;
    }

    public final exb e(String str) {
        this.a.getClass();
        return new exb(str);
    }
}
