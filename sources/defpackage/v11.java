package defpackage;
public final class v11 implements Runnable {
    public final byte a;
    public final l21 b;

    public v11(l21 l21Var, byte b) {
        this.a = b;
        this.b = l21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l21 l21Var = this.b;
        switch (b) {
            case 0:
                l21Var.onExitTransitionStart();
                return;
            case 1:
                l21Var.onEnterTransitionStart();
                return;
            default:
                try {
                    l21Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
