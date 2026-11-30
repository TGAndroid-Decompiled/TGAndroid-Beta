package defpackage;
public final class r66 implements Runnable {
    public final byte a;
    public final y66 b;

    public r66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                n01.u(y66Var.getParentActivity(), sc6.M0(2131745875, null));
                return;
            case 1:
                y66Var.r.d.requestFocus();
                gl.F3(y66Var.r.d);
                return;
            default:
                y66Var.r.d.clearFocus();
                gl.u1(y66Var.r.d);
                return;
        }
    }
}
