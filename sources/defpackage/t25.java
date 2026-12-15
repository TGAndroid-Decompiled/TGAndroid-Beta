package defpackage;
public final class t25 implements Runnable {
    public final byte a;
    public final n35 b;
    public final qmc c;

    public t25(n35 n35Var, qmc qmcVar, byte b) {
        this.a = b;
        this.b = n35Var;
        this.c = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        n35 n35Var = this.b;
        switch (b) {
            case 0:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                return;
            case 1:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                return;
            default:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                return;
        }
    }
}
