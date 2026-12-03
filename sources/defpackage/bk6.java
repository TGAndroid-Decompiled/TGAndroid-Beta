package defpackage;
public final class bk6 implements Runnable {
    public final byte a;
    public final ck6 b;

    public bk6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                dk6 dk6Var = ck6Var.d;
                if (ck6Var.b) {
                    boolean z = dk6Var.M;
                    k79 k79Var = dk6Var.L;
                    ej1 ej1Var = dk6Var.n;
                    if (z && System.currentTimeMillis() - ck6Var.a >= 10000) {
                        ej1Var.setAnimation(k79Var);
                        k79Var.J(0, false, false);
                        k79Var.u0 = new bk6(ck6Var, (byte) 1);
                        ej1Var.d();
                        ck6Var.a = System.currentTimeMillis();
                    }
                    ej1Var.postDelayed(ck6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                ol.d3(new bk6(ck6Var, (byte) 2));
                return;
            default:
                dk6 dk6Var2 = ck6Var.d;
                k79 k79Var2 = dk6Var2.K;
                k79Var2.J(0, false, false);
                dk6Var2.n.setAnimation(k79Var2);
                return;
        }
    }
}
