package defpackage;
public final class j21 implements Runnable {
    public final byte a;
    public final z21 b;

    public j21(z21 z21Var, byte b) {
        this.a = b;
        this.b = z21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z21 z21Var = this.b;
        switch (b) {
            case 0:
                z21Var.onExitTransitionStart();
                return;
            case 1:
                z21Var.onEnterTransitionStart();
                return;
            default:
                try {
                    z21Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
