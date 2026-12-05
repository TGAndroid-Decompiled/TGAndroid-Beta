package defpackage;
public final class nk6 implements Runnable {
    public final byte a;
    public final ok6 b;

    public nk6(ok6 ok6Var, byte b) {
        this.a = b;
        this.b = ok6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok6 ok6Var = this.b;
        switch (b) {
            case 0:
                pk6 pk6Var = ok6Var.d;
                if (ok6Var.b) {
                    boolean z = pk6Var.M;
                    u89 u89Var = pk6Var.L;
                    ej1 ej1Var = pk6Var.n;
                    if (z && System.currentTimeMillis() - ok6Var.a >= 10000) {
                        ej1Var.setAnimation(u89Var);
                        u89Var.J(0, false, false);
                        u89Var.u0 = new nk6(ok6Var, (byte) 1);
                        ej1Var.d();
                        ok6Var.a = System.currentTimeMillis();
                    }
                    ej1Var.postDelayed(ok6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                pl.e3(new nk6(ok6Var, (byte) 2));
                return;
            default:
                pk6 pk6Var2 = ok6Var.d;
                u89 u89Var2 = pk6Var2.K;
                u89Var2.J(0, false, false);
                pk6Var2.n.setAnimation(u89Var2);
                return;
        }
    }
}
