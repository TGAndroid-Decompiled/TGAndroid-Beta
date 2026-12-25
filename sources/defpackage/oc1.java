package defpackage;
public final class oc1 implements Runnable {
    public final byte a;
    public final qc1 b;

    public oc1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                qc1Var.x = false;
                qc1Var.c();
                return;
            default:
                qc1Var.a.setVisibility(4);
                return;
        }
    }
}
