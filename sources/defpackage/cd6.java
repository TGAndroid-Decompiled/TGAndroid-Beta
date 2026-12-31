package defpackage;
public final class cd6 extends dd6 implements t66 {
    public final w66 e;
    public final hn7 f;

    public cd6(hn7 hn7Var, w66 w66Var, ow7 ow7Var) {
        super(hn7Var, ow7Var);
        this.f = hn7Var;
        this.e = w66Var;
    }

    @Override
    public final void b(w66 w66Var, m66 m66Var) {
        w66 w66Var2 = this.e;
        n66 n66Var = w66Var2.m().b;
        if (n66Var == n66.a) {
            this.f.h(this.a);
            return;
        }
        n66 n66Var2 = null;
        while (n66Var2 != n66Var) {
            a(e());
            n66Var2 = n66Var;
            n66Var = w66Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(w66 w66Var) {
        if (this.e == w66Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(n66.d) >= 0) {
            return true;
        }
        return false;
    }
}
