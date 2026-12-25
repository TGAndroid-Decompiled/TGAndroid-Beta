package defpackage;
public final class ut1 implements Runnable {
    public final byte a;
    public final vt1 b;

    public ut1(vt1 vt1Var, byte b) {
        this.a = b;
        this.b = vt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vt1 vt1Var = this.b;
        switch (b) {
            case 0:
                vt1Var.W = null;
                wx1 wx1Var = vt1Var.X;
                if (wx1Var.pa != -1) {
                    wx1Var.getNotificationCenter().j(wx1Var.pa);
                    wx1Var.pa = -1;
                }
                if (e41.a) {
                    rk4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                vt1Var.W = null;
                wx1 wx1Var2 = vt1Var.X;
                if (wx1Var2.pa != -1) {
                    wx1Var2.getNotificationCenter().j(wx1Var2.pa);
                    wx1Var2.pa = -1;
                }
                if (e41.a) {
                    rk4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
