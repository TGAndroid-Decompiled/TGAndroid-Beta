package defpackage;
public final class c31 implements Runnable {
    public final byte a;
    public final s31 b;

    public c31(s31 s31Var, byte b) {
        this.a = b;
        this.b = s31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s31 s31Var = this.b;
        switch (b) {
            case 0:
                s31Var.onExitTransitionStart();
                return;
            case 1:
                s31Var.onEnterTransitionStart();
                return;
            default:
                try {
                    s31Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
