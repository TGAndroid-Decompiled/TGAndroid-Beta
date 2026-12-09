package defpackage;
public final class s21 implements Runnable {
    public final byte a;
    public final i31 b;

    public s21(i31 i31Var, byte b) {
        this.a = b;
        this.b = i31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i31 i31Var = this.b;
        switch (b) {
            case 0:
                i31Var.onExitTransitionStart();
                return;
            case 1:
                i31Var.onEnterTransitionStart();
                return;
            default:
                try {
                    i31Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
