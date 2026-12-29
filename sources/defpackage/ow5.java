package defpackage;

import java.util.regex.Pattern;
public abstract class ow5 {
    public ht6 a;
    public rq6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        ht6 ht6Var = this.a;
        ht6Var.g = this.d;
        String c = ht6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public rq6 b() {
        String a = a(wc0.e);
        if (a != null) {
            String n = eu2.n(1, 1, a);
            ts5 ts5Var = new ts5("mailto:".concat(n), null, (byte) 1);
            ts5Var.b(new nie(n));
            return ts5Var;
        }
        String a2 = a(wc0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = eu2.n(1, 1, a2);
        ts5 ts5Var2 = new ts5(n2, null, (byte) 1);
        ts5Var2.b(new nie(n2));
        return ts5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        ht6 ht6Var = this.a;
        ht6Var.g = this.d;
        ht6Var.c(ht6.k);
        this.d = this.a.g;
    }

    public final nie e(String str) {
        this.a.getClass();
        return new nie(str);
    }
}
