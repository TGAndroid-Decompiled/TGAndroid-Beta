package defpackage;
public final class ea2 extends wt8 {
    public boolean a;
    public final int b;
    public final va2 c;

    public ea2(va2 va2Var, int i) {
        this.c = va2Var;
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
