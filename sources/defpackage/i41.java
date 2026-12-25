package defpackage;
public final class i41 implements Runnable {
    public final byte a;
    public final y41 b;

    public i41(y41 y41Var, byte b) {
        this.a = b;
        this.b = y41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y41 y41Var = this.b;
        switch (b) {
            case 0:
                y41Var.onExitTransitionStart();
                return;
            case 1:
                y41Var.onEnterTransitionStart();
                return;
            default:
                try {
                    y41Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
