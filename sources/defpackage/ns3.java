package defpackage;
public final class ns3 implements Runnable {
    public final byte a;
    public final os3 b;

    public ns3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                if (os3Var.L > 0) {
                    os3Var.dualToggleShape();
                    try {
                        os3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                os3Var.focusToPoint((int) os3Var.J, (int) os3Var.K);
                return;
        }
    }
}
