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
                yv1 yv1Var = gs1Var.X;
                if (yv1Var.qa != -1) {
                    yv1Var.getNotificationCenter().j(yv1Var.qa);
                    yv1Var.qa = -1;
                }
                if (z21.a) {
                    ug4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                gs1Var.W = null;
                yv1 yv1Var2 = gs1Var.X;
                if (yv1Var2.qa != -1) {
                    yv1Var2.getNotificationCenter().j(yv1Var2.qa);
                    yv1Var2.qa = -1;
                }
                if (z21.a) {
                    ug4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
