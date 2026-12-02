package defpackage;
public final class m96 implements Runnable {
    public final byte a;
    public final t96 b;

    public m96(t96 t96Var, byte b) {
        this.a = b;
        this.b = t96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t96 t96Var = this.b;
        switch (b) {
            case 0:
                k11.u(t96Var.getParentActivity(), pf6.M0(2131745870, null));
                return;
            case 1:
                t96Var.r.d.requestFocus();
                ol.F3(t96Var.r.d);
                return;
            default:
                t96Var.r.d.clearFocus();
                ol.u1(t96Var.r.d);
                return;
        }
    }
}
