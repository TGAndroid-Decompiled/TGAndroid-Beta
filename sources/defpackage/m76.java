package defpackage;
public final class m76 implements Runnable {
    public final byte a;
    public final t76 b;

    public m76(t76 t76Var, byte b) {
        this.a = b;
        this.b = t76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t76 t76Var = this.b;
        switch (b) {
            case 0:
                m11.u(t76Var.getParentActivity(), nd6.M0(2131745851, null));
                return;
            case 1:
                t76Var.r.d.requestFocus();
                hm.E3(t76Var.r.d);
                return;
            default:
                t76Var.r.d.clearFocus();
                hm.t1(t76Var.r.d);
                return;
        }
    }
}
