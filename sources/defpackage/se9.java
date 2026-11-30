package defpackage;
public final class se9 implements Runnable {
    public final byte a;
    public final xf9 b;
    public final hcc[] c;
    public final gv5 d;

    public se9(xf9 xf9Var, hcc[] hccVarArr, gv5 gv5Var, byte b) {
        this.a = b;
        this.b = xf9Var;
        this.c = hccVarArr;
        this.d = gv5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gv5 gv5Var = this.d;
        hcc[] hccVarArr = this.c;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                of9 of9Var = xf9Var.e;
                if (!of9Var.l.isEmpty()) {
                    of9Var.l.clear();
                    of9Var.p();
                    hcc hccVar = hccVarArr[0];
                    if (hccVar != null) {
                        hccVar.g3.O(true);
                    }
                    gv5Var.y0 = true;
                    return;
                }
                return;
            case 1:
                of9 of9Var2 = xf9Var.e;
                if (!of9Var2.k.isEmpty()) {
                    of9Var2.k.clear();
                    of9Var2.p();
                    hcc hccVar2 = hccVarArr[0];
                    if (hccVar2 != null) {
                        hccVar2.g3.O(true);
                    }
                    gv5Var.y0 = true;
                    return;
                }
                return;
            default:
                of9 of9Var3 = xf9Var.e;
                if (!of9Var3.m.isEmpty()) {
                    of9Var3.m.clear();
                    of9Var3.p();
                    hcc hccVar3 = hccVarArr[0];
                    if (hccVar3 != null) {
                        hccVar3.g3.O(true);
                    }
                    gv5Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
