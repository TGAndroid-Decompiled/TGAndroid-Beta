package defpackage;
public final class iu1 extends m01 {
    public final fc2 d;
    public final mu1 e;

    public iu1(mu1 mu1Var, fc2 fc2Var) {
        this.e = mu1Var;
        this.d = fc2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            hl.e3(new bp1(this.e.a, (byte) 7), 250L);
        }
    }

    @Override
    public final void d() {
        cv1 cv1Var = this.e.a;
        fc2 fc2Var = this.d;
        cv1Var.pc = fc2Var.getMessageObject().e1();
        cv1Var.qc = 2;
        cv1Var.rc = null;
        fc2Var.invalidate();
    }
}
