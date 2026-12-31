package defpackage;
public final class r21 implements Runnable {
    public final byte a;
    public final h31 b;

    public r21(h31 h31Var, byte b) {
        this.a = b;
        this.b = h31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h31 h31Var = this.b;
        switch (b) {
            case 0:
                h31Var.onExitTransitionStart();
                return;
            case 1:
                h31Var.onEnterTransitionStart();
                return;
            default:
                try {
                    h31Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
