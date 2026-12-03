package defpackage;
public final class oc1 extends un {
    public final byte e0;
    public final pc1 f0;

    public oc1(pc1 pc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = pc1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        pc1 pc1Var = this.f0;
        switch (b) {
            case 0:
                pc1Var.invalidateSelf();
                return;
            default:
                pc1Var.invalidateSelf();
                return;
        }
    }
}
