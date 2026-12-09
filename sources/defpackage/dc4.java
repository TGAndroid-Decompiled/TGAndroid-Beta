package defpackage;
public final class dc4 implements Runnable {
    public final byte a;
    public final qc4 b;

    public dc4(qc4 qc4Var, byte b) {
        this.a = b;
        this.b = qc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qc4 qc4Var = this.b;
        switch (b) {
            case 0:
                qc4Var.C();
                return;
            default:
                qc4Var.requestLayout();
                return;
        }
    }
}
