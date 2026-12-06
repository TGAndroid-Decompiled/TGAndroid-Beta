package defpackage;
public final class sk6 implements Runnable {
    public final byte a;
    public final tk6 b;

    public sk6(tk6 tk6Var, byte b) {
        this.a = b;
        this.b = tk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tk6 tk6Var = this.b;
        switch (b) {
            case 0:
                uk6 uk6Var = tk6Var.d;
                if (tk6Var.b) {
                    boolean z = uk6Var.M;
                    d99 d99Var = uk6Var.L;
                    kj1 kj1Var = uk6Var.n;
                    if (z && System.currentTimeMillis() - tk6Var.a >= 10000) {
                        kj1Var.setAnimation(d99Var);
                        d99Var.J(0, false, false);
                        d99Var.u0 = new sk6(tk6Var, (byte) 1);
                        kj1Var.d();
                        tk6Var.a = System.currentTimeMillis();
                    }
                    kj1Var.postDelayed(tk6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                ul.e3(new sk6(tk6Var, (byte) 2));
                return;
            default:
                uk6 uk6Var2 = tk6Var.d;
                d99 d99Var2 = uk6Var2.K;
                d99Var2.J(0, false, false);
                uk6Var2.n.setAnimation(d99Var2);
                return;
        }
    }
}
