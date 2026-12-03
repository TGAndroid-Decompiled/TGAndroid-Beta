package defpackage;
public final class qd6 extends rd6 implements b76 {
    public final e76 e;
    public final rn7 f;

    public qd6(rn7 rn7Var, e76 e76Var, zv7 zv7Var) {
        super(rn7Var, zv7Var);
        this.f = rn7Var;
        this.e = e76Var;
    }

    @Override
    public final void b(e76 e76Var, u66 u66Var) {
        e76 e76Var2 = this.e;
        v66 v66Var = e76Var2.m().b;
        if (v66Var == v66.a) {
            this.f.h(this.a);
            return;
        }
        v66 v66Var2 = null;
        while (v66Var2 != v66Var) {
            a(e());
            v66Var2 = v66Var;
            v66Var = e76Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(e76 e76Var) {
        if (this.e == e76Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(v66.d) >= 0) {
            return true;
        }
        return false;
    }
}
