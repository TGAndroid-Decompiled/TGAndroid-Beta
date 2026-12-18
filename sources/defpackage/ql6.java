package defpackage;
public final class ql6 extends rl6 implements bf6 {
    public final ef6 e;
    public final ew7 f;

    public ql6(ew7 ew7Var, ef6 ef6Var, m58 m58Var) {
        super(ew7Var, m58Var);
        this.f = ew7Var;
        this.e = ef6Var;
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        ef6 ef6Var2 = this.e;
        ve6 ve6Var = ef6Var2.m().b;
        if (ve6Var == ve6.a) {
            this.f.h(this.a);
            return;
        }
        ve6 ve6Var2 = null;
        while (ve6Var2 != ve6Var) {
            a(e());
            ve6Var2 = ve6Var;
            ve6Var = ef6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(ef6 ef6Var) {
        if (this.e == ef6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(ve6.d) >= 0) {
            return true;
        }
        return false;
    }
}
