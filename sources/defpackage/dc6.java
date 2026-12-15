package defpackage;
public final class dc6 implements Runnable {
    public final byte a;
    public final kc6 b;

    public dc6(kc6 kc6Var, byte b) {
        this.a = b;
        this.b = kc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc6 kc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(kc6Var.getParentActivity(), fi6.M0(2131745796, null));
                return;
            case 1:
                kc6Var.r.d.requestFocus();
                bm.H3(kc6Var.r.d);
                return;
            default:
                kc6Var.r.d.clearFocus();
                bm.w1(kc6Var.r.d);
                return;
        }
    }
}
