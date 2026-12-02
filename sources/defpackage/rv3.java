package defpackage;
public final class rv3 extends tn {
    public final byte e0;
    public final zv3 f0;

    public rv3(zv3 zv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = zv3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        zv3 zv3Var = this.f0;
        switch (b) {
            case 0:
                zv3Var.invalidate();
                return;
            default:
                zv3Var.invalidate();
                return;
        }
    }
}
