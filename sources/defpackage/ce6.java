package defpackage;
public final class ce6 extends de6 implements m76 {
    public final p76 e;
    public final do7 f;

    public ce6(do7 do7Var, p76 p76Var, jx7 jx7Var) {
        super(do7Var, jx7Var);
        this.f = do7Var;
        this.e = p76Var;
    }

    @Override
    public final void b(p76 p76Var, f76 f76Var) {
        p76 p76Var2 = this.e;
        g76 g76Var = p76Var2.m().b;
        if (g76Var == g76.a) {
            this.f.h(this.a);
            return;
        }
        g76 g76Var2 = null;
        while (g76Var2 != g76Var) {
            a(e());
            g76Var2 = g76Var;
            g76Var = p76Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(p76 p76Var) {
        if (this.e == p76Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(g76.d) >= 0) {
            return true;
        }
        return false;
    }
}
