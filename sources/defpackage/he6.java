package defpackage;
public final class he6 extends ie6 implements r76 {
    public final u76 e;
    public final jo7 f;

    public he6(jo7 jo7Var, u76 u76Var, qx7 qx7Var) {
        super(jo7Var, qx7Var);
        this.f = jo7Var;
        this.e = u76Var;
    }

    @Override
    public final void b(u76 u76Var, k76 k76Var) {
        u76 u76Var2 = this.e;
        l76 l76Var = u76Var2.m().b;
        if (l76Var == l76.a) {
            this.f.h(this.a);
            return;
        }
        l76 l76Var2 = null;
        while (l76Var2 != l76Var) {
            a(e());
            l76Var2 = l76Var;
            l76Var = u76Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(u76 u76Var) {
        if (this.e == u76Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(l76.d) >= 0) {
            return true;
        }
        return false;
    }
}
