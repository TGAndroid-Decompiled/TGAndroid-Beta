package defpackage;
public final class l96 implements Runnable {
    public final byte a;
    public final s96 b;

    public l96(s96 s96Var, byte b) {
        this.a = b;
        this.b = s96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s96 s96Var = this.b;
        switch (b) {
            case 0:
                k11.u(s96Var.getParentActivity(), of6.M0(2131745870, null));
                return;
            case 1:
                s96Var.r.d.requestFocus();
                ol.F3(s96Var.r.d);
                return;
            default:
                s96Var.r.d.clearFocus();
                ol.u1(s96Var.r.d);
                return;
        }
    }
}
