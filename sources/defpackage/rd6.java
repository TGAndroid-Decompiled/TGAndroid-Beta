package defpackage;
public final class rd6 extends sd6 implements c76 {
    public final f76 e;
    public final sn7 f;

    public rd6(sn7 sn7Var, f76 f76Var, aw7 aw7Var) {
        super(sn7Var, aw7Var);
        this.f = sn7Var;
        this.e = f76Var;
    }

    @Override
    public final void b(f76 f76Var, v66 v66Var) {
        f76 f76Var2 = this.e;
        w66 w66Var = f76Var2.m().b;
        if (w66Var == w66.a) {
            this.f.h(this.a);
            return;
        }
        w66 w66Var2 = null;
        while (w66Var2 != w66Var) {
            a(e());
            w66Var2 = w66Var;
            w66Var = f76Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(f76 f76Var) {
        if (this.e == f76Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(w66.d) >= 0) {
            return true;
        }
        return false;
    }
}
