package defpackage;
public final class gc6 implements Runnable {
    public final byte a;
    public final nc6 b;

    public gc6(nc6 nc6Var, byte b) {
        this.a = b;
        this.b = nc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nc6 nc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(nc6Var.getParentActivity(), ii6.M0(2131745796, null));
                return;
            case 1:
                nc6Var.r.d.requestFocus();
                bm.H3(nc6Var.r.d);
                return;
            default:
                nc6Var.r.d.clearFocus();
                bm.w1(nc6Var.r.d);
                return;
        }
    }
}
