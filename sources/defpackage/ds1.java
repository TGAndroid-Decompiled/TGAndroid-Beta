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
                yv1 yv1Var = es1Var.X;
                if (yv1Var.qa != -1) {
                    yv1Var.getNotificationCenter().j(yv1Var.qa);
                    yv1Var.qa = -1;
                }
                if (y21.a) {
                    tg4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                es1Var.W = null;
                yv1 yv1Var2 = es1Var.X;
                if (yv1Var2.qa != -1) {
                    yv1Var2.getNotificationCenter().j(yv1Var2.qa);
                    yv1Var2.qa = -1;
                }
                if (y21.a) {
                    tg4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
