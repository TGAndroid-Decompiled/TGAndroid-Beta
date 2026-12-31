package defpackage;
public final class d41 implements Runnable {
    public final byte a;
    public final j31 b;

    public d41(j31 j31Var, byte b) {
        this.a = b;
        this.b = j31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j31 j31Var = this.b;
        switch (b) {
            case 0:
                j31Var.performHapticFeedback(3, 2);
                return;
            default:
                j31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
