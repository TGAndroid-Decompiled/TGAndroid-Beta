package defpackage;
public final class c96 implements Runnable {
    public final byte a;
    public final i96 b;

    public c96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                j4h.u(i96Var.getParentActivity(), rf6.M0(2131745685, null));
                return;
            case 1:
                i96Var.r.d.requestFocus();
                pm.J3(i96Var.r.d);
                return;
            default:
                i96Var.r.d.clearFocus();
                pm.x1(i96Var.r.d);
                return;
        }
    }
}
