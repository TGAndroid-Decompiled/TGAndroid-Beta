package defpackage;
public final class t62 extends ei8 {
    public boolean a;
    public final int b;
    public final i72 c;

    public t62(i72 i72Var, int i) {
        this.c = i72Var;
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
