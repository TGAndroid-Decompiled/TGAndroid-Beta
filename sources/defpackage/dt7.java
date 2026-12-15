package defpackage;
public final class dt7 extends lb6 {
    public final int I;
    public final et7 J;

    public dt7(et7 et7Var, int i) {
        super(1, false);
        this.J = et7Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.F3.X0(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
