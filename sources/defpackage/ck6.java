package defpackage;
public final class ck6 implements Runnable {
    public final byte a;
    public final dk6 b;

    public ck6(dk6 dk6Var, byte b) {
        this.a = b;
        this.b = dk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dk6 dk6Var = this.b;
        switch (b) {
            case 0:
                ek6 ek6Var = dk6Var.d;
                if (dk6Var.b) {
                    boolean z = ek6Var.M;
                    l79 l79Var = ek6Var.L;
                    ej1 ej1Var = ek6Var.n;
                    if (z && System.currentTimeMillis() - dk6Var.a >= 10000) {
                        ej1Var.setAnimation(l79Var);
                        l79Var.I(0, false, false);
                        l79Var.u0 = new ck6(dk6Var, (byte) 1);
                        ej1Var.d();
                        dk6Var.a = System.currentTimeMillis();
                    }
                    ej1Var.postDelayed(dk6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                ol.d3(new ck6(dk6Var, (byte) 2));
                return;
            default:
                ek6 ek6Var2 = dk6Var.d;
                l79 l79Var2 = ek6Var2.K;
                l79Var2.I(0, false, false);
                ek6Var2.n.setAnimation(l79Var2);
                return;
        }
    }
}
