package defpackage;
public final class ic6 implements Runnable {
    public final byte a;
    public final pc6 b;

    public ic6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(pc6Var.getParentActivity(), ki6.M0(2131745796, null));
                return;
            case 1:
                pc6Var.r.d.requestFocus();
                bm.H3(pc6Var.r.d);
                return;
            default:
                pc6Var.r.d.clearFocus();
                bm.w1(pc6Var.r.d);
                return;
        }
    }
}
