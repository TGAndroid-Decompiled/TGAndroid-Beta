package defpackage;
public final class ij6 implements Runnable {
    public final byte a;
    public final jj6 b;

    public ij6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                kj6 kj6Var = jj6Var.d;
                if (jj6Var.b) {
                    boolean z = kj6Var.M;
                    r69 r69Var = kj6Var.L;
                    ri1 ri1Var = kj6Var.n;
                    if (z && System.currentTimeMillis() - jj6Var.a >= 10000) {
                        ri1Var.setAnimation(r69Var);
                        r69Var.I(0, false, false);
                        r69Var.u0 = new ij6(jj6Var, (byte) 1);
                        ri1Var.d();
                        jj6Var.a = System.currentTimeMillis();
                    }
                    ri1Var.postDelayed(jj6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                gl.d3(new ij6(jj6Var, (byte) 2));
                return;
            default:
                kj6 kj6Var2 = jj6Var.d;
                r69 r69Var2 = kj6Var2.K;
                r69Var2.I(0, false, false);
                kj6Var2.n.setAnimation(r69Var2);
                return;
        }
    }
}
