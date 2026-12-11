package defpackage;
public final class fm6 implements ud {
    public final byte a;
    public final qm6 b;

    public fm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                qm6Var.c(true);
                qm6Var.v0.L1(0, true, null, true);
                return;
            default:
                qm6Var.v0.L1(0, true, null, true);
                return;
        }
    }
}
