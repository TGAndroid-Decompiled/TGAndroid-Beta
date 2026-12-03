package defpackage;
public final class dk6 implements Runnable {
    public final byte a;
    public final ek6 b;

    public dk6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                fk6 fk6Var = ek6Var.d;
                if (ek6Var.b) {
                    boolean z = fk6Var.M;
                    l79 l79Var = fk6Var.L;
                    fj1 fj1Var = fk6Var.n;
                    if (z && System.currentTimeMillis() - ek6Var.a >= 10000) {
                        fj1Var.setAnimation(l79Var);
                        l79Var.J(0, false, false);
                        l79Var.u0 = new dk6(ek6Var, (byte) 1);
                        fj1Var.d();
                        ek6Var.a = System.currentTimeMillis();
                    }
                    fj1Var.postDelayed(ek6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                pl.e3(new dk6(ek6Var, (byte) 2));
                return;
            default:
                fk6 fk6Var2 = ek6Var.d;
                l79 l79Var2 = fk6Var2.K;
                l79Var2.J(0, false, false);
                fk6Var2.n.setAnimation(l79Var2);
                return;
        }
    }
}
