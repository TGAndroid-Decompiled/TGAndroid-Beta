package defpackage;
public final class r62 extends gg8 {
    public boolean a;
    public final int b;
    public final h72 c;

    public r62(h72 h72Var, int i) {
        this.c = h72Var;
        this.b = i;
    }

    @Override
    public final void C() {
        if (this.a) {
            this.c.d0(this.b);
        }
    }

    @Override
    public final void I() {
        this.c.h0(this.b, null);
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
