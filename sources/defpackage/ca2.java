package defpackage;
public final class ca2 extends ws8 {
    public boolean a;
    public final int b;
    public final ta2 c;

    public ca2(ta2 ta2Var, int i) {
        this.c = ta2Var;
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
