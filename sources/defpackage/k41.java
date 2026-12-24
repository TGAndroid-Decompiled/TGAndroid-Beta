package defpackage;
public final class k41 implements Runnable {
    public final byte a;
    public final a51 b;

    public k41(a51 a51Var, byte b) {
        this.a = b;
        this.b = a51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a51 a51Var = this.b;
        switch (b) {
            case 0:
                a51Var.onExitTransitionStart();
                return;
            case 1:
                a51Var.onEnterTransitionStart();
                return;
            default:
                try {
                    a51Var.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
