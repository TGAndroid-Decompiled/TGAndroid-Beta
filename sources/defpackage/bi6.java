package defpackage;
public final class bi6 implements Runnable {
    public final byte a;
    public final ci6 b;

    public bi6(ci6 ci6Var, byte b) {
        this.a = b;
        this.b = ci6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci6 ci6Var = this.b;
        switch (b) {
            case 0:
                di6 di6Var = ci6Var.d;
                if (ci6Var.b) {
                    boolean z = di6Var.M;
                    q49 q49Var = di6Var.L;
                    dj1 dj1Var = di6Var.n;
                    if (z && System.currentTimeMillis() - ci6Var.a >= 10000) {
                        dj1Var.setAnimation(q49Var);
                        q49Var.I(0, false, false);
                        q49Var.u0 = new bi6(ci6Var, (byte) 1);
                        dj1Var.d();
                        ci6Var.a = System.currentTimeMillis();
                    }
                    dj1Var.postDelayed(ci6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                hm.c3(new bi6(ci6Var, (byte) 2));
                return;
            default:
                di6 di6Var2 = ci6Var.d;
                q49 q49Var2 = di6Var2.K;
                q49Var2.I(0, false, false);
                di6Var2.n.setAnimation(q49Var2);
                return;
        }
    }
}
