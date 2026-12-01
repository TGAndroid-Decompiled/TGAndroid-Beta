package defpackage;
public final class hj6 implements Runnable {
    public final byte a;
    public final ij6 b;

    public hj6(ij6 ij6Var, byte b) {
        this.a = b;
        this.b = ij6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                jj6 jj6Var = ij6Var.d;
                if (ij6Var.b) {
                    boolean z = jj6Var.M;
                    o69 o69Var = jj6Var.L;
                    ri1 ri1Var = jj6Var.n;
                    if (z && System.currentTimeMillis() - ij6Var.a >= 10000) {
                        ri1Var.setAnimation(o69Var);
                        o69Var.I(0, false, false);
                        o69Var.u0 = new hj6(ij6Var, (byte) 1);
                        ri1Var.d();
                        ij6Var.a = System.currentTimeMillis();
                    }
                    ri1Var.postDelayed(ij6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                gl.d3(new hj6(ij6Var, (byte) 2));
                return;
            default:
                jj6 jj6Var2 = ij6Var.d;
                o69 o69Var2 = jj6Var2.K;
                o69Var2.I(0, false, false);
                jj6Var2.n.setAnimation(o69Var2);
                return;
        }
    }
}
