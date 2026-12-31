package defpackage;
public final class jk9 implements Runnable {
    public final byte a;
    public final zk9 b;

    public jk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.O0();
                return;
            case 1:
                if (zk9Var.O0 != 0) {
                    zk9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (zk9Var.O0 != 1) {
                    zk9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (zk9Var.O0 != 2) {
                    zk9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                zk9Var.u0();
                return;
            case 5:
                zk9Var.D0(2147483646, 0, true);
                w97 w97Var = zk9Var.S0;
                if (w97Var != null) {
                    w97Var.f(false);
                    zk9Var.S0 = null;
                    return;
                }
                return;
            default:
                zk9Var.D0(0, 0, false);
                w97 w97Var2 = zk9Var.S0;
                if (w97Var2 != null) {
                    w97Var2.f(true);
                    zk9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
