package defpackage;
public final class is1 implements Runnable {
    public final byte a;
    public final js1 b;

    public is1(js1 js1Var, byte b) {
        this.a = b;
        this.b = js1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        js1 js1Var = this.b;
        switch (b) {
            case 0:
                js1Var.W = null;
                kw1 kw1Var = js1Var.X;
                if (kw1Var.ga != -1) {
                    kw1Var.getNotificationCenter().j(kw1Var.ga);
                    kw1Var.ga = -1;
                }
                if (o21.a) {
                    mf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                js1Var.W = null;
                kw1 kw1Var2 = js1Var.X;
                if (kw1Var2.ga != -1) {
                    kw1Var2.getNotificationCenter().j(kw1Var2.ga);
                    kw1Var2.ga = -1;
                }
                if (o21.a) {
                    mf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
