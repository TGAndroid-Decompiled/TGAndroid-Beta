package defpackage;
public final class lf6 extends mf6 implements w86 {
    public final z86 e;
    public final dp7 f;

    public lf6(dp7 dp7Var, z86 z86Var, iy7 iy7Var) {
        super(dp7Var, iy7Var);
        this.f = dp7Var;
        this.e = z86Var;
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        z86 z86Var2 = this.e;
        q86 q86Var = z86Var2.m().b;
        if (q86Var == q86.a) {
            this.f.h(this.a);
            return;
        }
        q86 q86Var2 = null;
        while (q86Var2 != q86Var) {
            a(e());
            q86Var2 = q86Var;
            q86Var = z86Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(z86 z86Var) {
        if (this.e == z86Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(q86.d) >= 0) {
            return true;
        }
        return false;
    }
}
