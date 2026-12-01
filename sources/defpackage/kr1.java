package defpackage;
public final class kr1 implements Runnable {
    public final byte a;
    public final lr1 b;

    public kr1(lr1 lr1Var, byte b) {
        this.a = b;
        this.b = lr1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lr1 lr1Var = this.b;
        switch (b) {
            case 0:
                lr1Var.W = null;
                ov1 ov1Var = lr1Var.X;
                if (ov1Var.ga != -1) {
                    ov1Var.getNotificationCenter().j(ov1Var.ga);
                    ov1Var.ga = -1;
                }
                if (r11.a) {
                    ae4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                lr1Var.W = null;
                ov1 ov1Var2 = lr1Var.X;
                if (ov1Var2.ga != -1) {
                    ov1Var2.getNotificationCenter().j(ov1Var2.ga);
                    ov1Var2.ga = -1;
                }
                if (r11.a) {
                    ae4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
