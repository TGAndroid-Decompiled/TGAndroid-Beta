package defpackage;
public final class mh6 implements Runnable {
    public final byte a;
    public final th6 b;

    public mh6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                l21.u(th6Var.getParentActivity(), on6.M0(2131745760, null));
                return;
            case 1:
                th6Var.r.d.requestFocus();
                cm.H3(th6Var.r.d);
                return;
            default:
                th6Var.r.d.clearFocus();
                cm.w1(th6Var.r.d);
                return;
        }
    }
}
