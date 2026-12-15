package defpackage;
public final class mv1 extends u11 {
    public final yd2 d;
    public final qv1 e;

    public mv1(qv1 qv1Var, yd2 yd2Var) {
        this.e = qv1Var;
        this.d = yd2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            bm.g3(new iq1(this.e.a, (byte) 8), 250L);
        }
    }

    @Override
    public final void d() {
        gw1 gw1Var = this.e.a;
        yd2 yd2Var = this.d;
        gw1Var.xc = yd2Var.getMessageObject().f1();
        gw1Var.yc = 2;
        gw1Var.zc = null;
        yd2Var.invalidate();
    }
}
