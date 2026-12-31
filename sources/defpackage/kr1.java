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
                wu1 wu1Var = lr1Var.X;
                if (wu1Var.qa != -1) {
                    wu1Var.getNotificationCenter().j(wu1Var.qa);
                    wu1Var.qa = -1;
                }
                if (n21.a) {
                    qe4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                lr1Var.W = null;
                wu1 wu1Var2 = lr1Var.X;
                if (wu1Var2.qa != -1) {
                    wu1Var2.getNotificationCenter().j(wu1Var2.qa);
                    wu1Var2.qa = -1;
                }
                if (n21.a) {
                    qe4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
