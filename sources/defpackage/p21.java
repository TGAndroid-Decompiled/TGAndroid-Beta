package defpackage;
public final class p21 implements Runnable {
    public final byte a;
    public final f31 b;

    public p21(f31 f31Var, byte b) {
        this.a = b;
        this.b = f31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f31 f31Var = this.b;
        switch (b) {
            case 0:
                f31Var.onExitTransitionStart();
                return;
            case 1:
                f31Var.onEnterTransitionStart();
                return;
            default:
                try {
                    f31Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
