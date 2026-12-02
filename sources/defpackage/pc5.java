package defpackage;
public final class pc5 implements Runnable {
    public final byte a;
    public final qc5 b;

    public pc5(qc5 qc5Var, byte b) {
        this.a = b;
        this.b = qc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qc5 qc5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = qc5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                ol.e3(new pc5(qc5Var, (byte) 2), 16L);
                return;
            case 1:
                tb tbVar2 = qc5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                qc5Var.b();
                return;
        }
    }
}
