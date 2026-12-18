package defpackage;
public final class k31 implements Runnable {
    public final byte a;
    public final a41 b;

    public k31(a41 a41Var, byte b) {
        this.a = b;
        this.b = a41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a41 a41Var = this.b;
        switch (b) {
            case 0:
                a41Var.onExitTransitionStart();
                return;
            case 1:
                a41Var.onEnterTransitionStart();
                return;
            default:
                try {
                    a41Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
