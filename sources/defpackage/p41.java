package defpackage;
public final class p41 implements Runnable {
    public final byte a;
    public final v31 b;

    public p41(v31 v31Var, byte b) {
        this.a = b;
        this.b = v31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v31 v31Var = this.b;
        switch (b) {
            case 0:
                v31Var.performHapticFeedback(3, 2);
                return;
            default:
                v31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
