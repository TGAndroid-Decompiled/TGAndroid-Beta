package defpackage;
public final class fx3 extends uo {
    public final byte e0;
    public final ox3 f0;

    public fx3(ox3 ox3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = ox3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        ox3 ox3Var = this.f0;
        switch (b) {
            case 0:
                ox3Var.invalidate();
                return;
            default:
                ox3Var.invalidate();
                return;
        }
    }
}
