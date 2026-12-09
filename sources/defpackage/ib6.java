package defpackage;
public final class ib6 implements Runnable {
    public final byte a;
    public final pb6 b;

    public ib6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                v11.u(pb6Var.getParentActivity(), kh6.M0(2131745820, null));
                return;
            case 1:
                pb6Var.r.d.requestFocus();
                bm.H3(pb6Var.r.d);
                return;
            default:
                pb6Var.r.d.clearFocus();
                bm.w1(pb6Var.r.d);
                return;
        }
    }
}
