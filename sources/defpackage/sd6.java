package defpackage;
public final class sd6 extends td6 implements d76 {
    public final g76 e;
    public final sn7 f;

    public sd6(sn7 sn7Var, g76 g76Var, aw7 aw7Var) {
        super(sn7Var, aw7Var);
        this.f = sn7Var;
        this.e = g76Var;
    }

    @Override
    public final void b(g76 g76Var, w66 w66Var) {
        g76 g76Var2 = this.e;
        x66 x66Var = g76Var2.m().b;
        if (x66Var == x66.a) {
            this.f.h(this.a);
            return;
        }
        x66 x66Var2 = null;
        while (x66Var2 != x66Var) {
            a(e());
            x66Var2 = x66Var;
            x66Var = g76Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(g76 g76Var) {
        if (this.e == g76Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(x66.d) >= 0) {
            return true;
        }
        return false;
    }
}
