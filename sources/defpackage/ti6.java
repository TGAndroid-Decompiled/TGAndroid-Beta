package defpackage;
public final class ti6 implements Runnable {
    public final byte a;
    public final aj6 b;

    public ti6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 0:
                k31.u(aj6Var.getParentActivity(), uo6.M0(2131745718, null));
                return;
            case 1:
                aj6Var.r.d.requestFocus();
                cn.I3(aj6Var.r.d);
                return;
            default:
                aj6Var.r.d.clearFocus();
                cn.x1(aj6Var.r.d);
                return;
        }
    }
}
