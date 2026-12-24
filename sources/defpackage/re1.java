package defpackage;
public final class re1 extends jp {
    public final byte e0;
    public final se1 f0;

    public re1(se1 se1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = se1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        se1 se1Var = this.f0;
        switch (b) {
            case 0:
                se1Var.invalidateSelf();
                return;
            default:
                se1Var.invalidateSelf();
                return;
        }
    }
}
