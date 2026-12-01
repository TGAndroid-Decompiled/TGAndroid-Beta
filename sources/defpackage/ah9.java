package defpackage;
public final class ah9 implements Runnable {
    public final byte a;
    public final fi9 b;
    public final qec[] c;
    public final hx5 d;

    public ah9(fi9 fi9Var, qec[] qecVarArr, hx5 hx5Var, byte b) {
        this.a = b;
        this.b = fi9Var;
        this.c = qecVarArr;
        this.d = hx5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hx5 hx5Var = this.d;
        qec[] qecVarArr = this.c;
        fi9 fi9Var = this.b;
        switch (b) {
            case 0:
                wh9 wh9Var = fi9Var.e;
                if (!wh9Var.l.isEmpty()) {
                    wh9Var.l.clear();
                    wh9Var.p();
                    qec qecVar = qecVarArr[0];
                    if (qecVar != null) {
                        qecVar.g3.O(true);
                    }
                    hx5Var.y0 = true;
                    return;
                }
                return;
            case 1:
                wh9 wh9Var2 = fi9Var.e;
                if (!wh9Var2.k.isEmpty()) {
                    wh9Var2.k.clear();
                    wh9Var2.p();
                    qec qecVar2 = qecVarArr[0];
                    if (qecVar2 != null) {
                        qecVar2.g3.O(true);
                    }
                    hx5Var.y0 = true;
                    return;
                }
                return;
            default:
                wh9 wh9Var3 = fi9Var.e;
                if (!wh9Var3.m.isEmpty()) {
                    wh9Var3.m.clear();
                    wh9Var3.p();
                    qec qecVar3 = qecVarArr[0];
                    if (qecVar3 != null) {
                        qecVar3.g3.O(true);
                    }
                    hx5Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
