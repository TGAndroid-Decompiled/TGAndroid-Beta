package defpackage;
public final class h82 extends xk8 {
    public boolean a;
    public final int b;
    public final x82 c;

    public h82(x82 x82Var, int i) {
        this.c = x82Var;
        this.b = i;
    }

    @Override
    public final void C() {
        if (this.a) {
            this.c.r0(this.b);
        }
    }

    @Override
    public final void I() {
        this.c.v0(this.b, null);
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
