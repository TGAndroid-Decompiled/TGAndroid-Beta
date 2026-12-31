package defpackage;
public final class ov3 extends wo {
    public final byte e0;
    public final xv3 f0;

    public ov3(xv3 xv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = xv3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        xv3 xv3Var = this.f0;
        switch (b) {
            case 0:
                xv3Var.invalidate();
                return;
            default:
                xv3Var.invalidate();
                return;
        }
    }
}
