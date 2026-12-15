package defpackage;
public final class hg6 extends ig6 implements s96 {
    public final v96 e;
    public final zp7 f;

    public hg6(zp7 zp7Var, v96 v96Var, fz7 fz7Var) {
        super(zp7Var, fz7Var);
        this.f = zp7Var;
        this.e = v96Var;
    }

    @Override
    public final void b(v96 v96Var, l96 l96Var) {
        v96 v96Var2 = this.e;
        m96 m96Var = v96Var2.m().b;
        if (m96Var == m96.a) {
            this.f.h(this.a);
            return;
        }
        m96 m96Var2 = null;
        while (m96Var2 != m96Var) {
            a(e());
            m96Var2 = m96Var;
            m96Var = v96Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(v96 v96Var) {
        if (this.e == v96Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(m96.d) >= 0) {
            return true;
        }
        return false;
    }
}
