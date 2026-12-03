package defpackage;
public final class sh9 implements Runnable {
    public final byte a;
    public final xi9 b;
    public final pfc[] c;
    public final by5 d;

    public sh9(xi9 xi9Var, pfc[] pfcVarArr, by5 by5Var, byte b) {
        this.a = b;
        this.b = xi9Var;
        this.c = pfcVarArr;
        this.d = by5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        by5 by5Var = this.d;
        pfc[] pfcVarArr = this.c;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                oi9 oi9Var = xi9Var.e;
                if (!oi9Var.l.isEmpty()) {
                    oi9Var.l.clear();
                    oi9Var.p();
                    pfc pfcVar = pfcVarArr[0];
                    if (pfcVar != null) {
                        pfcVar.g3.O(true);
                    }
                    by5Var.y0 = true;
                    return;
                }
                return;
            case 1:
                oi9 oi9Var2 = xi9Var.e;
                if (!oi9Var2.k.isEmpty()) {
                    oi9Var2.k.clear();
                    oi9Var2.p();
                    pfc pfcVar2 = pfcVarArr[0];
                    if (pfcVar2 != null) {
                        pfcVar2.g3.O(true);
                    }
                    by5Var.y0 = true;
                    return;
                }
                return;
            default:
                oi9 oi9Var3 = xi9Var.e;
                if (!oi9Var3.m.isEmpty()) {
                    oi9Var3.m.clear();
                    oi9Var3.p();
                    pfc pfcVar3 = pfcVarArr[0];
                    if (pfcVar3 != null) {
                        pfcVar3.g3.O(true);
                    }
                    by5Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
