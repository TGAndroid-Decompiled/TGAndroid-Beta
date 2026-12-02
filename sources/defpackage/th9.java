package defpackage;
public final class th9 implements Runnable {
    public final byte a;
    public final yi9 b;
    public final qfc[] c;
    public final cy5 d;

    public th9(yi9 yi9Var, qfc[] qfcVarArr, cy5 cy5Var, byte b) {
        this.a = b;
        this.b = yi9Var;
        this.c = qfcVarArr;
        this.d = cy5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cy5 cy5Var = this.d;
        qfc[] qfcVarArr = this.c;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                pi9 pi9Var = yi9Var.e;
                if (!pi9Var.l.isEmpty()) {
                    pi9Var.l.clear();
                    pi9Var.p();
                    qfc qfcVar = qfcVarArr[0];
                    if (qfcVar != null) {
                        qfcVar.g3.O(true);
                    }
                    cy5Var.y0 = true;
                    return;
                }
                return;
            case 1:
                pi9 pi9Var2 = yi9Var.e;
                if (!pi9Var2.k.isEmpty()) {
                    pi9Var2.k.clear();
                    pi9Var2.p();
                    qfc qfcVar2 = qfcVarArr[0];
                    if (qfcVar2 != null) {
                        qfcVar2.g3.O(true);
                    }
                    cy5Var.y0 = true;
                    return;
                }
                return;
            default:
                pi9 pi9Var3 = yi9Var.e;
                if (!pi9Var3.m.isEmpty()) {
                    pi9Var3.m.clear();
                    pi9Var3.p();
                    qfc qfcVar3 = qfcVarArr[0];
                    if (qfcVar3 != null) {
                        qfcVar3.g3.O(true);
                    }
                    cy5Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
