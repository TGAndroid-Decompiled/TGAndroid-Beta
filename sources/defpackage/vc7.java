package defpackage;
public final class vc7 implements Runnable {
    public final byte a;
    public final wc7 b;

    public vc7(wc7 wc7Var, byte b) {
        this.a = b;
        this.b = wc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wc7 wc7Var = this.b;
        switch (b) {
            case 0:
                wc7Var.W = null;
                if (o21.a) {
                    zf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                wc7Var.W = null;
                if (o21.a) {
                    zf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
