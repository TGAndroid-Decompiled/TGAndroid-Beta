package defpackage;
public final class rt5 implements Runnable {
    public final byte a;
    public final ut5 b;

    public rt5(ut5 ut5Var, byte b) {
        this.a = b;
        this.b = ut5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                t11 t11Var = ut5Var.A;
                if (t11Var != null) {
                    ut5Var.a.g(t11Var);
                    ut5Var.A = null;
                    return;
                }
                return;
            default:
                ut5Var.a(null, true, null);
                return;
        }
    }
}
