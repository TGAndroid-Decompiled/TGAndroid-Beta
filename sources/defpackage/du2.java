package defpackage;
public final class du2 implements Runnable {
    public final byte a;
    public final nu2 b;

    public du2(nu2 nu2Var, byte b) {
        this.a = b;
        this.b = nu2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu2 nu2Var = this.b;
        switch (b) {
            case 0:
                if (nu2Var.N) {
                    nu2Var.d.d.requestFocus();
                    pm.J3(nu2Var.d.d);
                    return;
                }
                return;
            case 1:
                nu2Var.l0();
                return;
            default:
                nu2Var.presentFragment(wu1.ra(nu2Var.L), true);
                return;
        }
    }
}
