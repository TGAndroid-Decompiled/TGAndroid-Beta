package defpackage;
public final class tc1 extends zn {
    public final byte e0;
    public final uc1 f0;

    public tc1(uc1 uc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = uc1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        uc1 uc1Var = this.f0;
        switch (b) {
            case 0:
                uc1Var.invalidateSelf();
                return;
            default:
                uc1Var.invalidateSelf();
                return;
        }
    }
}
