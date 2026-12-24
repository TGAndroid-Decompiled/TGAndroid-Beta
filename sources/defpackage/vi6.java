package defpackage;
public final class vi6 implements Runnable {
    public final byte a;
    public final cj6 b;

    public vi6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                m31.u(cj6Var.getParentActivity(), xo6.M0(2131745715, null));
                return;
            case 1:
                cj6Var.r.d.requestFocus();
                cn.I3(cj6Var.r.d);
                return;
            default:
                cj6Var.r.d.clearFocus();
                cn.x1(cj6Var.r.d);
                return;
        }
    }
}
