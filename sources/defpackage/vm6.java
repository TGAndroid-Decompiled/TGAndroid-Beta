package defpackage;
public final class vm6 implements Runnable {
    public final byte a;
    public final wm6 b;

    public vm6(wm6 wm6Var, byte b) {
        this.a = b;
        this.b = wm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wm6 wm6Var = this.b;
        switch (b) {
            case 0:
                xm6 xm6Var = wm6Var.d;
                if (wm6Var.b) {
                    boolean z = xm6Var.M;
                    db9 db9Var = xm6Var.L;
                    oj1 oj1Var = xm6Var.n;
                    if (z && System.currentTimeMillis() - wm6Var.a >= 10000) {
                        oj1Var.setAnimation(db9Var);
                        db9Var.J(0, false, false);
                        db9Var.u0 = new vm6(wm6Var, (byte) 1);
                        oj1Var.d();
                        wm6Var.a = System.currentTimeMillis();
                    }
                    oj1Var.postDelayed(wm6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                bm.f3(new vm6(wm6Var, (byte) 2));
                return;
            default:
                xm6 xm6Var2 = wm6Var.d;
                db9 db9Var2 = xm6Var2.K;
                db9Var2.J(0, false, false);
                xm6Var2.n.setAnimation(db9Var2);
                return;
        }
    }
}
