package defpackage;
public final class o05 implements Runnable {
    public final byte a;
    public final i15 b;
    public final qic c;

    public o05(i15 i15Var, qic qicVar, byte b) {
        this.a = b;
        this.b = i15Var;
        this.c = qicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                return;
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                return;
            default:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                return;
        }
    }
}
