package defpackage;
public final class hj6 implements Runnable {
    public final byte a;
    public final qj6 b;

    public hj6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                oj6 oj6Var = qj6Var.a;
                rj6 rj6Var = qj6Var.h0;
                oj6 oj6Var2 = qj6Var.b;
                if (oj6Var2 != null) {
                    if (rj6Var.d0) {
                        oj6Var.clearFocus();
                        oj6Var2.clearFocus();
                    } else if (oj6Var.length() != 0) {
                        oj6Var2.requestFocus();
                        if (!qj6Var.U) {
                            oj6Var2.setSelection(oj6Var2.length());
                        }
                        rj6Var.M1(oj6Var2);
                    } else {
                        oj6Var.requestFocus();
                        rj6Var.M1(oj6Var);
                    }
                }
                if (rj6Var.G == 0) {
                    qj6Var.s();
                    return;
                }
                return;
            case 1:
                qj6Var.postDelayed(new hj6(qj6Var, (byte) 2), 200L);
                return;
            case 2:
                qj6Var.h(null);
                return;
            case 3:
                qj6Var.t(true);
                return;
            default:
                qj6Var.h0.M1(qj6Var.b);
                return;
        }
    }
}
