package defpackage;
public final class nx3 implements Runnable {
    public final byte a;
    public final ox3 b;

    public nx3(ox3 ox3Var, byte b) {
        this.a = b;
        this.b = ox3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ox3 ox3Var = this.b;
        switch (b) {
            case 0:
                if (ox3Var.O > 0) {
                    ox3Var.dualToggleShape();
                    try {
                        ox3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                ox3Var.focusToPoint((int) ox3Var.M, (int) ox3Var.N);
                return;
        }
    }
}
