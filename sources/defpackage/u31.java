package defpackage;
public final class u31 implements Runnable {
    public final byte a;
    public final a31 b;

    public u31(a31 a31Var, byte b) {
        this.a = b;
        this.b = a31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a31 a31Var = this.b;
        switch (b) {
            case 0:
                a31Var.performHapticFeedback(3, 2);
                return;
            default:
                a31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
