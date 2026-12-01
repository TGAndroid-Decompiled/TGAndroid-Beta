package defpackage;
public final class duc extends k05 {
    public final rl1 E;

    public duc(rl1 rl1Var, rl1 rl1Var2) {
        super(rl1Var, 1.0f);
        this.E = rl1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
