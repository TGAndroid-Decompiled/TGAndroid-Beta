package defpackage;
public final class js3 implements Runnable {
    public final byte a;
    public final ks3 b;

    public js3(ks3 ks3Var, byte b) {
        this.a = b;
        this.b = ks3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ks3 ks3Var = this.b;
        switch (b) {
            case 0:
                if (ks3Var.L > 0) {
                    ks3Var.dualToggleShape();
                    try {
                        ks3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                ks3Var.focusToPoint((int) ks3Var.J, (int) ks3Var.K);
                return;
        }
    }
}
