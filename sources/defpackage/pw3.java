package defpackage;
public final class pw3 extends io {
    public final byte e0;
    public final xw3 f0;

    public pw3(xw3 xw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = xw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        xw3 xw3Var = this.f0;
        switch (b) {
            case 0:
                xw3Var.invalidate();
                return;
            default:
                xw3Var.invalidate();
                return;
        }
    }
}
