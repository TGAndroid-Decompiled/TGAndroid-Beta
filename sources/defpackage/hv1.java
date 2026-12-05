package defpackage;
public final class hv1 extends k11 {
    public final ld2 d;
    public final lv1 e;

    public hv1(lv1 lv1Var, ld2 ld2Var) {
        this.e = lv1Var;
        this.d = ld2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            pl.f3(new bq1(this.e.a, (byte) 8), 250L);
        }
    }

    @Override
    public final void d() {
        bw1 bw1Var = this.e.a;
        ld2 ld2Var = this.d;
        bw1Var.uc = ld2Var.getMessageObject().f1();
        bw1Var.vc = 2;
        bw1Var.wc = null;
        ld2Var.invalidate();
    }
}
