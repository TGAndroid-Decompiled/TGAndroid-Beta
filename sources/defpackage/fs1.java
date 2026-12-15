package defpackage;
public final class fs1 implements Runnable {
    public final byte a;
    public final gs1 b;

    public fs1(gs1 gs1Var, byte b) {
        this.a = b;
        this.b = gs1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gs1 gs1Var = this.b;
        switch (b) {
            case 0:
                gs1Var.W = null;
                gw1 gw1Var = gs1Var.X;
                if (gw1Var.ja != -1) {
                    gw1Var.getNotificationCenter().j(gw1Var.ja);
                    gw1Var.ja = -1;
                }
                if (o21.a) {
                    bg4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                gs1Var.W = null;
                gw1 gw1Var2 = gs1Var.X;
                if (gw1Var2.ja != -1) {
                    gw1Var2.getNotificationCenter().j(gw1Var2.ja);
                    gw1Var2.ja = -1;
                }
                if (o21.a) {
                    bg4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
