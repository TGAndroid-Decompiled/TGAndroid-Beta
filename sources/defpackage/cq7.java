package defpackage;
public final class cq7 extends a86 {
    public final int I;
    public final dq7 J;

    public cq7(dq7 dq7Var, int i) {
        super(1, false);
        this.J = dq7Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.v3.D0(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
