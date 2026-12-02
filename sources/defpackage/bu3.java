package defpackage;
public final class bu3 implements Runnable {
    public final byte a;
    public final cu3 b;

    public bu3(cu3 cu3Var, byte b) {
        this.a = b;
        this.b = cu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cu3 cu3Var = this.b;
        switch (b) {
            case 0:
                if (cu3Var.L > 0) {
                    cu3Var.dualToggleShape();
                    try {
                        cu3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                cu3Var.focusToPoint((int) cu3Var.J, (int) cu3Var.K);
                return;
        }
    }
}
