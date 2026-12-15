package defpackage;
public final class nw3 extends io {
    public final byte e0;
    public final vw3 f0;

    public nw3(vw3 vw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = vw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        vw3 vw3Var = this.f0;
        switch (b) {
            case 0:
                vw3Var.invalidate();
                return;
            default:
                vw3Var.invalidate();
                return;
        }
    }
}
