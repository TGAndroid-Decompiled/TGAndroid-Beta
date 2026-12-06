package defpackage;
public final class ds1 implements Runnable {
    public final byte a;
    public final es1 b;

    public ds1(es1 es1Var, byte b) {
        this.a = b;
        this.b = es1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es1 es1Var = this.b;
        switch (b) {
            case 0:
                es1Var.W = null;
                gw1 gw1Var = es1Var.X;
                if (gw1Var.ga != -1) {
                    gw1Var.getNotificationCenter().j(gw1Var.ga);
                    gw1Var.ga = -1;
                }
                if (j21.a) {
                    if4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                es1Var.W = null;
                gw1 gw1Var2 = es1Var.X;
                if (gw1Var2.ga != -1) {
                    gw1Var2.getNotificationCenter().j(gw1Var2.ga);
                    gw1Var2.ga = -1;
                }
                if (j21.a) {
                    if4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
