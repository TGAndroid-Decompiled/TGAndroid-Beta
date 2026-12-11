package defpackage;
public final class gs1 implements Runnable {
    public final byte a;
    public final hs1 b;

    public gs1(hs1 hs1Var, byte b) {
        this.a = b;
        this.b = hs1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs1 hs1Var = this.b;
        switch (b) {
            case 0:
                hs1Var.W = null;
                hw1 hw1Var = hs1Var.X;
                if (hw1Var.ka != -1) {
                    hw1Var.getNotificationCenter().j(hw1Var.ka);
                    hw1Var.ka = -1;
                }
                if (o21.a) {
                    lf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                hs1Var.W = null;
                hw1 hw1Var2 = hs1Var.X;
                if (hw1Var2.ka != -1) {
                    hw1Var2.getNotificationCenter().j(hw1Var2.ka);
                    hw1Var2.ka = -1;
                }
                if (o21.a) {
                    lf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
