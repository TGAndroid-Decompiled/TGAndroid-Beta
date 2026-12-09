package defpackage;
public final class mf6 extends nf6 implements y86 {
    public final b96 e;
    public final qp7 f;

    public mf6(qp7 qp7Var, b96 b96Var, vy7 vy7Var) {
        super(qp7Var, vy7Var);
        this.f = qp7Var;
        this.e = b96Var;
    }

    @Override
    public final void b(b96 b96Var, r86 r86Var) {
        b96 b96Var2 = this.e;
        s86 s86Var = b96Var2.m().b;
        if (s86Var == s86.a) {
            this.f.h(this.a);
            return;
        }
        s86 s86Var2 = null;
        while (s86Var2 != s86Var) {
            a(e());
            s86Var2 = s86Var;
            s86Var = b96Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(b96 b96Var) {
        if (this.e == b96Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(s86.d) >= 0) {
            return true;
        }
        return false;
    }
}
