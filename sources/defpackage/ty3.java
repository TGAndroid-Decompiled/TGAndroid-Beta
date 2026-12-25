package defpackage;
public final class ty3 implements Runnable {
    public final byte a;
    public final uy3 b;

    public ty3(uy3 uy3Var, byte b) {
        this.a = b;
        this.b = uy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uy3 uy3Var = this.b;
        switch (b) {
            case 0:
                if (uy3Var.O > 0) {
                    uy3Var.dualToggleShape();
                    try {
                        uy3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                uy3Var.focusToPoint((int) uy3Var.M, (int) uy3Var.N);
                return;
        }
    }
}
