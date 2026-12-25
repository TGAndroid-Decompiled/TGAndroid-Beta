package defpackage;
public final class v51 implements Runnable {
    public final byte a;
    public final b51 b;

    public v51(b51 b51Var, byte b) {
        this.a = b;
        this.b = b51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b51 b51Var = this.b;
        switch (b) {
            case 0:
                b51Var.performHapticFeedback(3, 2);
                return;
            default:
                b51Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
