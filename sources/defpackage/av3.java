package defpackage;
public final class av3 implements Runnable {
    public final byte a;
    public final bv3 b;

    public av3(bv3 bv3Var, byte b) {
        this.a = b;
        this.b = bv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bv3 bv3Var = this.b;
        switch (b) {
            case 0:
                if (bv3Var.L > 0) {
                    bv3Var.dualToggleShape();
                    try {
                        bv3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                bv3Var.focusToPoint((int) bv3Var.J, (int) bv3Var.K);
                return;
        }
    }
}
