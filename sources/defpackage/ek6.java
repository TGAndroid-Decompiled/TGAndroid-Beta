package defpackage;
public final class ek6 implements Runnable {
    public final byte a;
    public final fk6 b;

    public ek6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                gk6 gk6Var = fk6Var.d;
                if (fk6Var.b) {
                    boolean z = gk6Var.Q;
                    a79 a79Var = gk6Var.P;
                    aj1 aj1Var = gk6Var.n;
                    if (z && System.currentTimeMillis() - fk6Var.a >= 10000) {
                        aj1Var.setAnimation(a79Var);
                        a79Var.J(0, false, false);
                        a79Var.v0 = new ek6(fk6Var, (byte) 1);
                        aj1Var.d();
                        fk6Var.a = System.currentTimeMillis();
                    }
                    aj1Var.postDelayed(fk6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                pm.h3(new ek6(fk6Var, (byte) 2));
                return;
            default:
                gk6 gk6Var2 = fk6Var.d;
                a79 a79Var2 = gk6Var2.O;
                a79Var2.J(0, false, false);
                gk6Var2.n.setAnimation(a79Var2);
                return;
        }
    }
}
