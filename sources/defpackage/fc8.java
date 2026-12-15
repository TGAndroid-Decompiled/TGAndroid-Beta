package defpackage;
public final class fc8 implements Runnable {
    public final byte a;
    public final qc8 b;

    public fc8(qc8 qc8Var, byte b) {
        this.a = b;
        this.b = qc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qc8 qc8Var = this.b;
        switch (b) {
            case 0:
                if (qc8Var.H) {
                    qc8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                qc8Var.h();
                return;
            default:
                int i = qc8.r0;
                qc8Var.h();
                return;
        }
    }
}
