package defpackage;
public final class mg6 extends ng6 implements aa6 {
    public final da6 e;
    public final hq7 f;

    public mg6(hq7 hq7Var, da6 da6Var, pz7 pz7Var) {
        super(hq7Var, pz7Var);
        this.f = hq7Var;
        this.e = da6Var;
    }

    @Override
    public final void b(da6 da6Var, t96 t96Var) {
        da6 da6Var2 = this.e;
        u96 u96Var = da6Var2.m().b;
        if (u96Var == u96.a) {
            this.f.h(this.a);
            return;
        }
        u96 u96Var2 = null;
        while (u96Var2 != u96Var) {
            a(e());
            u96Var2 = u96Var;
            u96Var = da6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(da6 da6Var) {
        if (this.e == da6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(u96.d) >= 0) {
            return true;
        }
        return false;
    }
}
