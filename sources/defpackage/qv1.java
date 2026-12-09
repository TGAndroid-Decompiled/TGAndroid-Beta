package defpackage;
public final class qv1 extends u11 {
    public final vd2 d;
    public final uv1 e;

    public qv1(uv1 uv1Var, vd2 vd2Var) {
        this.e = uv1Var;
        this.d = vd2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            bm.g3(new mq1(this.e.a, (byte) 8), 250L);
        }
    }

    @Override
    public final void d() {
        kw1 kw1Var = this.e.a;
        vd2 vd2Var = this.d;
        kw1Var.uc = vd2Var.getMessageObject().f1();
        kw1Var.vc = 2;
        kw1Var.wc = null;
        vd2Var.invalidate();
    }
}
