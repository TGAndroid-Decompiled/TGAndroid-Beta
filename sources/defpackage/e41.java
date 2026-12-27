package defpackage;
public final class e41 implements Runnable {
    public final byte a;
    public final u41 b;

    public e41(u41 u41Var, byte b) {
        this.a = b;
        this.b = u41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u41 u41Var = this.b;
        switch (b) {
            case 0:
                u41Var.onExitTransitionStart();
                return;
            case 1:
                u41Var.onEnterTransitionStart();
                return;
            default:
                try {
                    u41Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
