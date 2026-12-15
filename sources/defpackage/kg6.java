package defpackage;
public final class kg6 extends lg6 implements v96 {
    public final y96 e;
    public final dq7 f;

    public kg6(dq7 dq7Var, y96 y96Var, jz7 jz7Var) {
        super(dq7Var, jz7Var);
        this.f = dq7Var;
        this.e = y96Var;
    }

    @Override
    public final void b(y96 y96Var, o96 o96Var) {
        y96 y96Var2 = this.e;
        p96 p96Var = y96Var2.m().b;
        if (p96Var == p96.a) {
            this.f.h(this.a);
            return;
        }
        p96 p96Var2 = null;
        while (p96Var2 != p96Var) {
            a(e());
            p96Var2 = p96Var;
            p96Var = y96Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(y96 y96Var) {
        if (this.e == y96Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(p96.d) >= 0) {
            return true;
        }
        return false;
    }
}
