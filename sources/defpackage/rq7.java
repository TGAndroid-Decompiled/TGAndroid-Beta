package defpackage;
public final class rq7 extends u86 {
    public final int I;
    public final sq7 J;

    public rq7(sq7 sq7Var, int i) {
        super(1, false);
        this.J = sq7Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.v3.F0(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
