package defpackage;
public final class ov3 implements Runnable {
    public final byte a;
    public final pv3 b;

    public ov3(pv3 pv3Var, byte b) {
        this.a = b;
        this.b = pv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pv3 pv3Var = this.b;
        switch (b) {
            case 0:
                if (pv3Var.O > 0) {
                    pv3Var.dualToggleShape();
                    try {
                        pv3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                pv3Var.focusToPoint((int) pv3Var.M, (int) pv3Var.N);
                return;
        }
    }
}
