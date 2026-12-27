package defpackage;
public final class py3 implements Runnable {
    public final byte a;
    public final qy3 b;

    public py3(qy3 qy3Var, byte b) {
        this.a = b;
        this.b = qy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy3 qy3Var = this.b;
        switch (b) {
            case 0:
                if (qy3Var.O > 0) {
                    qy3Var.dualToggleShape();
                    try {
                        qy3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                qy3Var.focusToPoint((int) qy3Var.M, (int) qy3Var.N);
                return;
        }
    }
}
