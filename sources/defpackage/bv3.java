package defpackage;
public final class bv3 implements Runnable {
    public final byte a;
    public final cv3 b;

    public bv3(cv3 cv3Var, byte b) {
        this.a = b;
        this.b = cv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cv3 cv3Var = this.b;
        switch (b) {
            case 0:
                if (cv3Var.L > 0) {
                    cv3Var.dualToggleShape();
                    try {
                        cv3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                cv3Var.focusToPoint((int) cv3Var.J, (int) cv3Var.K);
                return;
        }
    }
}
