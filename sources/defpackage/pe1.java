package defpackage;
public final class pe1 extends jp {
    public final byte e0;
    public final qe1 f0;

    public pe1(qe1 qe1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = qe1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        qe1 qe1Var = this.f0;
        switch (b) {
            case 0:
                qe1Var.invalidateSelf();
                return;
            default:
                qe1Var.invalidateSelf();
                return;
        }
    }
}
