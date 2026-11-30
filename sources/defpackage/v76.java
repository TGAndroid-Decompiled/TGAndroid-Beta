package defpackage;
public final class v76 implements Runnable {
    public final byte a;
    public final c86 b;

    public v76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                n01.u(c86Var.getParentActivity(), xd6.M0(2131745875, null));
                return;
            case 1:
                c86Var.r.d.requestFocus();
                hl.F3(c86Var.r.d);
                return;
            default:
                c86Var.r.d.clearFocus();
                hl.u1(c86Var.r.d);
                return;
        }
    }
}
