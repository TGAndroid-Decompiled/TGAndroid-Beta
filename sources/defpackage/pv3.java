package defpackage;
public final class pv3 implements Runnable {
    public final byte a;
    public final qv3 b;

    public pv3(qv3 qv3Var, byte b) {
        this.a = b;
        this.b = qv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv3 qv3Var = this.b;
        switch (b) {
            case 0:
                if (qv3Var.O > 0) {
                    qv3Var.dualToggleShape();
                    try {
                        qv3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                qv3Var.focusToPoint((int) qv3Var.M, (int) qv3Var.N);
                return;
        }
    }
}
