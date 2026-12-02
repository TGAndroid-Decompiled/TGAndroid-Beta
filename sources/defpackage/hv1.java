package defpackage;
public final class hv1 extends j11 {
    public final ld2 d;
    public final lv1 e;

    public hv1(lv1 lv1Var, ld2 ld2Var) {
        this.e = lv1Var;
        this.d = ld2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            ol.e3(new aq1(this.e.a, (byte) 7), 250L);
        }
    }

    @Override
    public final void d() {
        bw1 bw1Var = this.e.a;
        ld2 ld2Var = this.d;
        bw1Var.pc = ld2Var.getMessageObject().e1();
        bw1Var.qc = 2;
        bw1Var.rc = null;
        ld2Var.invalidate();
    }
}
