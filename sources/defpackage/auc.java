package defpackage;
public final class auc extends j05 {
    public final rl1 E;

    public auc(rl1 rl1Var, rl1 rl1Var2) {
        super(rl1Var, 1.0f);
        this.E = rl1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
