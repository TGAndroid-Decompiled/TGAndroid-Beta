package defpackage;
public final class qb6 extends rb6 implements c56 {
    public final f56 e;
    public final vl7 f;

    public qb6(vl7 vl7Var, f56 f56Var, ht7 ht7Var) {
        super(vl7Var, ht7Var);
        this.f = vl7Var;
        this.e = f56Var;
    }

    @Override
    public final void b(f56 f56Var, v46 v46Var) {
        f56 f56Var2 = this.e;
        w46 w46Var = f56Var2.m().b;
        if (w46Var == w46.a) {
            this.f.h(this.a);
            return;
        }
        w46 w46Var2 = null;
        while (w46Var2 != w46Var) {
            a(e());
            w46Var2 = w46Var;
            w46Var = f56Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(f56 f56Var) {
        if (this.e == f56Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(w46.d) >= 0) {
            return true;
        }
        return false;
    }
}
