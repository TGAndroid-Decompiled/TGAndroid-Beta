package defpackage;
public final class avc extends e15 {
    public final em1 E;

    public avc(em1 em1Var, em1 em1Var2) {
        super(em1Var, 1.0f);
        this.E = em1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
