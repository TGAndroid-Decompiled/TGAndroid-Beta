package defpackage;
public final class ru7 extends xb6 {
    public final int I;
    public final su7 J;

    public ru7(su7 su7Var, int i) {
        super(1, false);
        this.J = su7Var;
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
