package defpackage;
public final class dz3 extends jo {
    public final byte e0;
    public final lz3 f0;

    public dz3(lz3 lz3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = lz3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        lz3 lz3Var = this.f0;
        switch (b) {
            case 0:
                lz3Var.invalidate();
                return;
            default:
                lz3Var.invalidate();
                return;
        }
    }
}
