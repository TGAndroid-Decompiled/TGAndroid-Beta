package defpackage;
public final class uu1 extends x01 {
    public final yc2 d;
    public final yu1 e;

    public uu1(yu1 yu1Var, yc2 yc2Var) {
        this.e = yu1Var;
        this.d = yc2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            gl.e3(new np1(this.e.a, (byte) 7), 250L);
        }
    }

    @Override
    public final void d() {
        ov1 ov1Var = this.e.a;
        yc2 yc2Var = this.d;
        ov1Var.pc = yc2Var.getMessageObject().e1();
        ov1Var.qc = 2;
        ov1Var.rc = null;
        yc2Var.invalidate();
    }
}
