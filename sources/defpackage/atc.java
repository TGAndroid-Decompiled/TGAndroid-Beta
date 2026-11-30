package defpackage;
public final class atc extends nz4 {
    public final fl1 E;

    public atc(fl1 fl1Var, fl1 fl1Var2) {
        super(fl1Var, 1.0f);
        this.E = fl1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
