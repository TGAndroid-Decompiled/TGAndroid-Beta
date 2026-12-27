package defpackage;
public final class ed2 implements Runnable {
    public final byte a;
    public final qd2 b;

    public ed2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                qd2Var.g0 = true;
                qd2Var.q0();
                return;
            case 1:
                qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.d0));
                qd2Var.n0();
                return;
            case 2:
                qd2Var.p0(false);
                return;
            case 3:
                qd2Var.g0 = true;
                if (qd2Var.b.length() > 0) {
                    qd2Var.k0(qd2Var.b.getText().toString());
                }
                qd2Var.q0();
                return;
            case 4:
                qd2Var.n0();
                return;
            default:
                qd2Var.p0(true);
                return;
        }
    }
}
