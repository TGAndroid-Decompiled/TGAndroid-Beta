package defpackage;
public final class bc1 extends gn {
    public final byte e0;
    public final cc1 f0;

    public bc1(cc1 cc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = cc1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        cc1 cc1Var = this.f0;
        switch (b) {
            case 0:
                cc1Var.invalidateSelf();
                return;
            default:
                cc1Var.invalidateSelf();
                return;
        }
    }
}
