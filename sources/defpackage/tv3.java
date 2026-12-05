package defpackage;
public final class tv3 extends un {
    public final byte e0;
    public final bw3 f0;

    public tv3(bw3 bw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = bw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        bw3 bw3Var = this.f0;
        switch (b) {
            case 0:
                bw3Var.invalidate();
                return;
            default:
                bw3Var.invalidate();
                return;
        }
    }
}
