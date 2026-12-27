package defpackage;
public final class s08 extends xh6 {
    public final int I;
    public final t08 J;

    public s08(t08 t08Var, int i) {
        super(1, false);
        this.J = t08Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.F3.b1(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
