package defpackage;
public final class qc8 implements Runnable {
    public final byte a;
    public final qub b;

    public qc8(qub qubVar, byte b) {
        this.a = b;
        this.b = qubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qub qubVar = this.b;
        switch (b) {
            case 0:
                id8 id8Var = qubVar.U1;
                if (id8Var != null) {
                    id8Var.E0();
                    return;
                }
                return;
            default:
                qubVar.k2.t1.setVisibility(8);
                return;
        }
    }
}
