package defpackage;
public final class it3 implements Runnable {
    public final byte a;
    public final jt3 b;

    public it3(jt3 jt3Var, byte b) {
        this.a = b;
        this.b = jt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt3 jt3Var = this.b;
        switch (b) {
            case 0:
                if (jt3Var.L > 0) {
                    jt3Var.dualToggleShape();
                    try {
                        jt3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                jt3Var.focusToPoint((int) jt3Var.J, (int) jt3Var.K);
                return;
        }
    }
}
