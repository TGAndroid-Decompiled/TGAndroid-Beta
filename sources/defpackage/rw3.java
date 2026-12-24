package defpackage;
public final class rw3 extends io {
    public final byte e0;
    public final zw3 f0;

    public rw3(zw3 zw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = zw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        zw3 zw3Var = this.f0;
        switch (b) {
            case 0:
                zw3Var.invalidate();
                return;
            default:
                zw3Var.invalidate();
                return;
        }
    }
}
