package defpackage;
public final class hb7 implements Runnable {
    public final byte a;
    public final ib7 b;

    public hb7(ib7 ib7Var, byte b) {
        this.a = b;
        this.b = ib7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ib7 ib7Var = this.b;
        switch (b) {
            case 0:
                ib7Var.W = null;
                if (j21.a) {
                    if4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                ib7Var.W = null;
                if (j21.a) {
                    if4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
