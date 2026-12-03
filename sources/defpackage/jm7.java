package defpackage;
public final class jm7 implements Runnable {
    public final byte a;
    public final qm7 b;

    public jm7(qm7 qm7Var, byte b) {
        this.a = b;
        this.b = qm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qm7 qm7Var = this.b;
        switch (b) {
            case 0:
                qm7Var.dismiss();
                return;
            case 1:
                qm7Var.W0(true, false);
                return;
            default:
                qm7Var.W0(true, false);
                return;
        }
    }
}
