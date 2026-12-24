package defpackage;
public final class ot6 implements Runnable {
    public final byte a;
    public final pt6 b;

    public ot6(pt6 pt6Var, byte b) {
        this.a = b;
        this.b = pt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pt6 pt6Var = this.b;
        switch (b) {
            case 0:
                qt6 qt6Var = pt6Var.d;
                if (pt6Var.b) {
                    boolean z = qt6Var.Q;
                    vj9 vj9Var = qt6Var.P;
                    hl1 hl1Var = qt6Var.n;
                    if (z && System.currentTimeMillis() - pt6Var.a >= 10000) {
                        hl1Var.setAnimation(vj9Var);
                        vj9Var.J(0, false, false);
                        vj9Var.v0 = new ot6(pt6Var, (byte) 1);
                        hl1Var.d();
                        pt6Var.a = System.currentTimeMillis();
                    }
                    hl1Var.postDelayed(pt6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                cn.g3(new ot6(pt6Var, (byte) 2));
                return;
            default:
                qt6 qt6Var2 = pt6Var.d;
                vj9 vj9Var2 = qt6Var2.O;
                vj9Var2.J(0, false, false);
                qt6Var2.n.setAnimation(vj9Var2);
                return;
        }
    }
}
