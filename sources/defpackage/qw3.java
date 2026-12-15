package defpackage;
public final class qw3 extends io {
    public final byte e0;
    public final yw3 f0;

    public qw3(yw3 yw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = yw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        yw3 yw3Var = this.f0;
        switch (b) {
            case 0:
                yw3Var.invalidate();
                return;
            default:
                yw3Var.invalidate();
                return;
        }
    }
}
