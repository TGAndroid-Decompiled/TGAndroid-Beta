package defpackage;
public final class h92 extends js8 {
    public boolean a;
    public final int b;
    public final y92 c;

    public h92(y92 y92Var, int i) {
        this.c = y92Var;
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
