package defpackage;
public final class ra7 implements Runnable {
    public final byte a;
    public final sa7 b;

    public ra7(sa7 sa7Var, byte b) {
        this.a = b;
        this.b = sa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                sa7Var.W = null;
                if (e21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                sa7Var.W = null;
                if (e21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
