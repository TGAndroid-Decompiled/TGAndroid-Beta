package defpackage;
public final class k11 implements Runnable {
    public final byte a;
    public final a21 b;

    public k11(a21 a21Var, byte b) {
        this.a = b;
        this.b = a21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a21 a21Var = this.b;
        switch (b) {
            case 0:
                a21Var.onExitTransitionStart();
                return;
            case 1:
                a21Var.onEnterTransitionStart();
                return;
            default:
                try {
                    a21Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
