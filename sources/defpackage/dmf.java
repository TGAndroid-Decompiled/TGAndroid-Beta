package defpackage;
public final class dmf extends t45 {
    public final wh2 H;

    public dmf(wh2 wh2Var, wh2 wh2Var2) {
        super(wh2Var, 1.0f);
        this.H = wh2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
