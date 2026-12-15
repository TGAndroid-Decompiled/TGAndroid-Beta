package defpackage;
public final class e82 extends ul8 {
    public boolean a;
    public final int b;
    public final v82 c;

    public e82(v82 v82Var, int i) {
        this.c = v82Var;
        this.b = i;
    }

    @Override
    public final void C() {
        if (this.a) {
            this.c.s0(this.b);
        }
    }

    @Override
    public final void I() {
        this.c.w0(this.b, null);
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
