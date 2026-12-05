package defpackage;
public final class du3 implements Runnable {
    public final byte a;
    public final eu3 b;

    public du3(eu3 eu3Var, byte b) {
        this.a = b;
        this.b = eu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eu3 eu3Var = this.b;
        switch (b) {
            case 0:
                if (eu3Var.L > 0) {
                    eu3Var.dualToggleShape();
                    try {
                        eu3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                eu3Var.focusToPoint((int) eu3Var.J, (int) eu3Var.K);
                return;
        }
    }
}
