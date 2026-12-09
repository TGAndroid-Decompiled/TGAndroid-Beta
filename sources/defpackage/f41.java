package defpackage;
public final class f41 implements Runnable {
    public final byte a;
    public final l31 b;

    public f41(l31 l31Var, byte b) {
        this.a = b;
        this.b = l31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l31 l31Var = this.b;
        switch (b) {
            case 0:
                l31Var.performHapticFeedback(3, 2);
                return;
            default:
                l31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
