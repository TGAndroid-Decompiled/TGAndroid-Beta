package defpackage;
public final class bw3 extends ho {
    public final byte e0;
    public final jw3 f0;

    public bw3(jw3 jw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = jw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        jw3 jw3Var = this.f0;
        switch (b) {
            case 0:
                jw3Var.invalidate();
                return;
            default:
                jw3Var.invalidate();
                return;
        }
    }
}
