package defpackage;
public final class hu3 implements Runnable {
    public final byte a;
    public final iu3 b;

    public hu3(iu3 iu3Var, byte b) {
        this.a = b;
        this.b = iu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iu3 iu3Var = this.b;
        switch (b) {
            case 0:
                if (iu3Var.L > 0) {
                    iu3Var.dualToggleShape();
                    try {
                        iu3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                iu3Var.focusToPoint((int) iu3Var.J, (int) iu3Var.K);
                return;
        }
    }
}
