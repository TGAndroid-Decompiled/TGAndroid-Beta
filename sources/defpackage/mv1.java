package defpackage;
public final class mv1 extends p11 {
    public final qd2 d;
    public final qv1 e;

    public mv1(qv1 qv1Var, qd2 qd2Var) {
        this.e = qv1Var;
        this.d = qd2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            ul.f3(new hq1(this.e.a, (byte) 8), 250L);
        }
    }

    @Override
    public final void d() {
        gw1 gw1Var = this.e.a;
        qd2 qd2Var = this.d;
        gw1Var.uc = qd2Var.getMessageObject().f1();
        gw1Var.vc = 2;
        gw1Var.wc = null;
        qd2Var.invalidate();
    }
}
