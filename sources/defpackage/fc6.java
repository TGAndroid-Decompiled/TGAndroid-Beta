package defpackage;
public final class fc6 implements Runnable {
    public final byte a;
    public final mc6 b;

    public fc6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(mc6Var.getParentActivity(), hi6.M0(2131745796, null));
                return;
            case 1:
                mc6Var.r.d.requestFocus();
                bm.H3(mc6Var.r.d);
                return;
            default:
                mc6Var.r.d.clearFocus();
                bm.w1(mc6Var.r.d);
                return;
        }
    }
}
