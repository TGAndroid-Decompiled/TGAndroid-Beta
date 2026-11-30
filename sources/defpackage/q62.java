package defpackage;
public final class q62 extends ye8 {
    public boolean a;
    public final int b;
    public final g72 c;

    public q62(g72 g72Var, int i) {
        this.c = g72Var;
        this.b = i;
    }

    @Override
    public final void C() {
        if (this.a) {
            this.c.c0(this.b);
        }
    }

    @Override
    public final void I() {
        this.c.g0(this.b, null);
    }

    @Override
    public final void W() {
        this.a = true;
    }

    @Override
    public final boolean y() {
        return false;
    }
}
