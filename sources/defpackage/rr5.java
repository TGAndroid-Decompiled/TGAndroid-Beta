package defpackage;

import java.util.regex.Pattern;
public abstract class rr5 {
    public fn6 a;
    public yk6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        fn6 fn6Var = this.a;
        fn6Var.g = this.d;
        String c = fn6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public yk6 b() {
        String a = a(ub0.e);
        if (a != null) {
            String n = ht2.n(1, 1, a);
            yn5 yn5Var = new yn5("mailto:".concat(n), null, (byte) 1);
            yn5Var.b(new rnb(n));
            return yn5Var;
        }
        String a2 = a(ub0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = ht2.n(1, 1, a2);
        yn5 yn5Var2 = new yn5(n2, null, (byte) 1);
        yn5Var2.b(new rnb(n2));
        return yn5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        fn6 fn6Var = this.a;
        fn6Var.g = this.d;
        fn6Var.c(fn6.k);
        this.d = this.a.g;
    }

    public final rnb e(String str) {
        this.a.getClass();
        return new rnb(str);
    }
}
