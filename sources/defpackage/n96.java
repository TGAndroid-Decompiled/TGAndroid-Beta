package defpackage;
public final class n96 implements Runnable {
    public final byte a;
    public final u96 b;

    public n96(u96 u96Var, byte b) {
        this.a = b;
        this.b = u96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u96 u96Var = this.b;
        switch (b) {
            case 0:
                l11.u(u96Var.getParentActivity(), qf6.M0(2131745868, null));
                return;
            case 1:
                u96Var.r.d.requestFocus();
                pl.G3(u96Var.r.d);
                return;
            default:
                u96Var.r.d.clearFocus();
                pl.v1(u96Var.r.d);
                return;
        }
    }
}
