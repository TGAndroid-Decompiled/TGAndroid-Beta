package defpackage;
public final class sv3 extends un {
    public final byte e0;
    public final aw3 f0;

    public sv3(aw3 aw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = aw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        aw3 aw3Var = this.f0;
        switch (b) {
            case 0:
                aw3Var.invalidate();
                return;
            default:
                aw3Var.invalidate();
                return;
        }
    }
}
