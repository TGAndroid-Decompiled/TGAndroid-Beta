package defpackage;
public final class jg6 extends kg6 implements u96 {
    public final x96 e;
    public final cq7 f;

    public jg6(cq7 cq7Var, x96 x96Var, iz7 iz7Var) {
        super(cq7Var, iz7Var);
        this.f = cq7Var;
        this.e = x96Var;
    }

    @Override
    public final void b(x96 x96Var, n96 n96Var) {
        x96 x96Var2 = this.e;
        o96 o96Var = x96Var2.m().b;
        if (o96Var == o96.a) {
            this.f.h(this.a);
            return;
        }
        o96 o96Var2 = null;
        while (o96Var2 != o96Var) {
            a(e());
            o96Var2 = o96Var;
            o96Var = x96Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(x96 x96Var) {
        if (this.e == x96Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(o96.d) >= 0) {
            return true;
        }
        return false;
    }
}
