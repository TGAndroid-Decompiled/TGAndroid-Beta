package defpackage;
public final class o41 implements Runnable {
    public final byte a;
    public final u31 b;

    public o41(u31 u31Var, byte b) {
        this.a = b;
        this.b = u31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u31 u31Var = this.b;
        switch (b) {
            case 0:
                u31Var.performHapticFeedback(3, 2);
                return;
            default:
                u31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
