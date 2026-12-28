package defpackage;
public final class mt7 extends tb6 {
    public final int I;
    public final nt7 J;

    public mt7(nt7 nt7Var, int i) {
        super(1, false);
        this.J = nt7Var;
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
