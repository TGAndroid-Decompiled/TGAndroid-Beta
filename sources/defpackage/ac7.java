package defpackage;
public final class ac7 implements Runnable {
    public final byte a;
    public final bc7 b;

    public ac7(bc7 bc7Var, byte b) {
        this.a = b;
        this.b = bc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bc7 bc7Var = this.b;
        switch (b) {
            case 0:
                bc7Var.W = null;
                if (o21.a) {
                    lf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                bc7Var.W = null;
                if (o21.a) {
                    lf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
