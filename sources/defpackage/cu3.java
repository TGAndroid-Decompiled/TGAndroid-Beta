package defpackage;
public final class cu3 implements Runnable {
    public final byte a;
    public final du3 b;

    public cu3(du3 du3Var, byte b) {
        this.a = b;
        this.b = du3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        du3 du3Var = this.b;
        switch (b) {
            case 0:
                if (du3Var.L > 0) {
                    du3Var.dualToggleShape();
                    try {
                        du3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                du3Var.focusToPoint((int) du3Var.J, (int) du3Var.K);
                return;
        }
    }
}
