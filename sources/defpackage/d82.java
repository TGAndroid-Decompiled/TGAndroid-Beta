package defpackage;
public final class d82 extends qj8 {
    public boolean a;
    public final int b;
    public final t82 c;

    public d82(t82 t82Var, int i) {
        this.c = t82Var;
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
