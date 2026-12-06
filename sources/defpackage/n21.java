package defpackage;
public final class n21 implements Runnable {
    public final byte a;
    public final d31 b;

    public n21(d31 d31Var, byte b) {
        this.a = b;
        this.b = d31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d31 d31Var = this.b;
        switch (b) {
            case 0:
                d31Var.onExitTransitionStart();
                return;
            case 1:
                d31Var.onEnterTransitionStart();
                return;
            default:
                try {
                    d31Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
