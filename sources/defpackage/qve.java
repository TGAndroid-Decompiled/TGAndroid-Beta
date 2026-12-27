package defpackage;
public final class qve extends u85 {
    public final jk2 H;

    public qve(jk2 jk2Var, jk2 jk2Var2) {
        super(jk2Var, 1.0f);
        this.H = jk2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
