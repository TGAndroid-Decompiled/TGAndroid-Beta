package defpackage;
public final class lc6 implements Runnable {
    public final byte a;
    public final sc6 b;

    public lc6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                e21.u(sc6Var.getParentActivity(), ki6.M0(2131745718, null));
                return;
            case 1:
                sc6Var.r.d.requestFocus();
                nm.J3(sc6Var.r.d);
                return;
            default:
                sc6Var.r.d.clearFocus();
                nm.x1(sc6Var.r.d);
                return;
        }
    }
}
