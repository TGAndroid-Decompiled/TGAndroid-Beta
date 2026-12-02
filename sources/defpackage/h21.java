package defpackage;
public final class h21 implements Runnable {
    public final byte a;
    public final x21 b;

    public h21(x21 x21Var, byte b) {
        this.a = b;
        this.b = x21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x21 x21Var = this.b;
        switch (b) {
            case 0:
                x21Var.onExitTransitionStart();
                return;
            case 1:
                x21Var.onEnterTransitionStart();
                return;
            default:
                try {
                    x21Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
