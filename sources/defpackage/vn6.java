package defpackage;
public final class vn6 implements Runnable {
    public final byte a;
    public final wn6 b;

    public vn6(wn6 wn6Var, byte b) {
        this.a = b;
        this.b = wn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wn6 wn6Var = this.b;
        switch (b) {
            case 0:
                xn6 xn6Var = wn6Var.d;
                if (wn6Var.b) {
                    boolean z = xn6Var.Q;
                    ic9 ic9Var = xn6Var.P;
                    rj1 rj1Var = xn6Var.n;
                    if (z && System.currentTimeMillis() - wn6Var.a >= 10000) {
                        rj1Var.setAnimation(ic9Var);
                        ic9Var.J(0, false, false);
                        ic9Var.v0 = new vn6(wn6Var, (byte) 1);
                        rj1Var.d();
                        wn6Var.a = System.currentTimeMillis();
                    }
                    rj1Var.postDelayed(wn6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                nm.h3(new vn6(wn6Var, (byte) 2));
                return;
            default:
                xn6 xn6Var2 = wn6Var.d;
                ic9 ic9Var2 = xn6Var2.O;
                ic9Var2.J(0, false, false);
                xn6Var2.n.setAnimation(ic9Var2);
                return;
        }
    }
}
