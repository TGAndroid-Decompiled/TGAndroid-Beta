package defpackage;
public final class ht3 implements Runnable {
    public final byte a;
    public final it3 b;

    public ht3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                if (it3Var.L > 0) {
                    it3Var.dualToggleShape();
                    try {
                        it3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                it3Var.focusToPoint((int) it3Var.J, (int) it3Var.K);
                return;
        }
    }
}
