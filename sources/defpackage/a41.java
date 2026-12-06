package defpackage;
public final class a41 implements Runnable {
    public final byte a;
    public final g31 b;

    public a41(g31 g31Var, byte b) {
        this.a = b;
        this.b = g31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g31 g31Var = this.b;
        switch (b) {
            case 0:
                g31Var.performHapticFeedback(3, 2);
                return;
            default:
                g31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
