package defpackage;
public final class iv1 extends k11 {
    public final md2 d;
    public final mv1 e;

    public iv1(mv1 mv1Var, md2 md2Var) {
        this.e = mv1Var;
        this.d = md2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            pl.f3(new bq1(this.e.a, (byte) 7), 250L);
        }
    }

    @Override
    public final void d() {
        cw1 cw1Var = this.e.a;
        md2 md2Var = this.d;
        cw1Var.pc = md2Var.getMessageObject().f1();
        cw1Var.qc = 2;
        cw1Var.rc = null;
        md2Var.invalidate();
    }
}
