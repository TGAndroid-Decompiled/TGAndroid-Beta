package defpackage;
public final class qg6 extends rg6 implements ea6 {
    public final ha6 e;
    public final mr7 f;

    public qg6(mr7 mr7Var, ha6 ha6Var, v08 v08Var) {
        super(mr7Var, v08Var);
        this.f = mr7Var;
        this.e = ha6Var;
    }

    @Override
    public final void b(ha6 ha6Var, x96 x96Var) {
        ha6 ha6Var2 = this.e;
        y96 y96Var = ha6Var2.m().b;
        if (y96Var == y96.a) {
            this.f.h(this.a);
            return;
        }
        y96 y96Var2 = null;
        while (y96Var2 != y96Var) {
            a(e());
            y96Var2 = y96Var;
            y96Var = ha6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(ha6 ha6Var) {
        if (this.e == ha6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(y96.d) >= 0) {
            return true;
        }
        return false;
    }
}
