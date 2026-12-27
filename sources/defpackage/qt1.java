package defpackage;
public final class qt1 implements Runnable {
    public final byte a;
    public final rt1 b;

    public qt1(rt1 rt1Var, byte b) {
        this.a = b;
        this.b = rt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rt1 rt1Var = this.b;
        switch (b) {
            case 0:
                rt1Var.W = null;
                rx1 rx1Var = rt1Var.X;
                if (rx1Var.qa != -1) {
                    rx1Var.getNotificationCenter().j(rx1Var.qa);
                    rx1Var.qa = -1;
                }
                if (a41.a) {
                    mk4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                rt1Var.W = null;
                rx1 rx1Var2 = rt1Var.X;
                if (rx1Var2.qa != -1) {
                    rx1Var2.getNotificationCenter().j(rx1Var2.qa);
                    rx1Var2.qa = -1;
                }
                if (a41.a) {
                    mk4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
