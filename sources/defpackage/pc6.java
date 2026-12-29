package defpackage;
public final class pc6 implements Runnable {
    public final byte a;
    public final wc6 b;

    public pc6(wc6 wc6Var, byte b) {
        this.a = b;
        this.b = wc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wc6 wc6Var = this.b;
        switch (b) {
            case 0:
                f21.u(wc6Var.getParentActivity(), fj6.M0(2131745685, null));
                return;
            case 1:
                wc6Var.r.d.requestFocus();
                nm.J3(wc6Var.r.d);
                return;
            default:
                wc6Var.r.d.clearFocus();
                nm.x1(wc6Var.r.d);
                return;
        }
    }
}
