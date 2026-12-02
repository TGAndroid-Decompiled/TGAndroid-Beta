package defpackage;
public final class n05 implements Runnable {
    public final byte a;
    public final h15 b;
    public final qic c;

    public n05(h15 h15Var, qic qicVar, byte b) {
        this.a = b;
        this.b = h15Var;
        this.c = qicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        h15 h15Var = this.b;
        switch (b) {
            case 0:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                return;
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                return;
            default:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                return;
        }
    }
}
