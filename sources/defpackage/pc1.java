package defpackage;
public final class pc1 extends io {
    public final byte e0;
    public final qc1 f0;

    public pc1(qc1 qc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = qc1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        qc1 qc1Var = this.f0;
        switch (b) {
            case 0:
                qc1Var.invalidateSelf();
                return;
            default:
                qc1Var.invalidateSelf();
                return;
        }
    }
}
