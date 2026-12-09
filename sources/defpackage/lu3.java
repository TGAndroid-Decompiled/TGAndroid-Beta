package defpackage;
public final class lu3 implements Runnable {
    public final byte a;
    public final mu3 b;

    public lu3(mu3 mu3Var, byte b) {
        this.a = b;
        this.b = mu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mu3 mu3Var = this.b;
        switch (b) {
            case 0:
                if (mu3Var.L > 0) {
                    mu3Var.dualToggleShape();
                    try {
                        mu3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                mu3Var.focusToPoint((int) mu3Var.J, (int) mu3Var.K);
                return;
        }
    }
}
