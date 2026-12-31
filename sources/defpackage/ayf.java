package defpackage;
public final class ayf extends a25 {
    public final kg2 H;

    public ayf(kg2 kg2Var, kg2 kg2Var2) {
        super(kg2Var, 1.0f);
        this.H = kg2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
