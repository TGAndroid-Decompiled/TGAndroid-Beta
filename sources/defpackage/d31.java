package defpackage;
public final class d31 implements Runnable {
    public final byte a;
    public final t31 b;

    public d31(t31 t31Var, byte b) {
        this.a = b;
        this.b = t31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t31 t31Var = this.b;
        switch (b) {
            case 0:
                t31Var.onExitTransitionStart();
                return;
            case 1:
                t31Var.onEnterTransitionStart();
                return;
            default:
                try {
                    t31Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
