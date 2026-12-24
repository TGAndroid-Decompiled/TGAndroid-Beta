package defpackage;
public final class jcd extends z85 {
    public final sk2 H;

    public jcd(sk2 sk2Var, sk2 sk2Var2) {
        super(sk2Var, 1.0f);
        this.H = sk2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
