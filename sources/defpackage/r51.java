package defpackage;
public final class r51 implements Runnable {
    public final byte a;
    public final x41 b;

    public r51(x41 x41Var, byte b) {
        this.a = b;
        this.b = x41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x41 x41Var = this.b;
        switch (b) {
            case 0:
                x41Var.performHapticFeedback(3, 2);
                return;
            default:
                x41Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
