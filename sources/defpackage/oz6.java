package defpackage;
public final class oz6 implements Runnable {
    public final byte a;
    public final uz6 b;
    public final qi8 c;

    public oz6(uz6 uz6Var, qi8 qi8Var, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = qi8Var;
    }

    @Override
    public final void run() {
        qub qubVar;
        byte b = this.a;
        qi8 qi8Var = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.p.N(uz6Var.f0(qi8Var));
                a70 a70Var = uz6Var.l;
                if (qi8Var.q().a(17)) {
                    qubVar = qi8Var.y0();
                } else {
                    qubVar = qub.a;
                }
                a70Var.w(qubVar);
                return;
            default:
                uz6Var.p.N(uz6Var.f0(qi8Var));
                return;
        }
    }
}
