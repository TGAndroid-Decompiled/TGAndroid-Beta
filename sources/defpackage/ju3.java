package defpackage;
public final class ju3 implements Runnable {
    public final byte a;
    public final ku3 b;

    public ju3(ku3 ku3Var, byte b) {
        this.a = b;
        this.b = ku3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ku3 ku3Var = this.b;
        switch (b) {
            case 0:
                if (ku3Var.L > 0) {
                    ku3Var.dualToggleShape();
                    try {
                        ku3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                ku3Var.focusToPoint((int) ku3Var.J, (int) ku3Var.K);
                return;
        }
    }
}
