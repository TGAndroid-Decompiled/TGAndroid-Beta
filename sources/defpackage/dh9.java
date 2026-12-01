package defpackage;
public final class dh9 implements Runnable {
    public final byte a;
    public final ii9 b;
    public final tec[] c;
    public final ix5 d;

    public dh9(ii9 ii9Var, tec[] tecVarArr, ix5 ix5Var, byte b) {
        this.a = b;
        this.b = ii9Var;
        this.c = tecVarArr;
        this.d = ix5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix5 ix5Var = this.d;
        tec[] tecVarArr = this.c;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                zh9 zh9Var = ii9Var.e;
                if (!zh9Var.l.isEmpty()) {
                    zh9Var.l.clear();
                    zh9Var.p();
                    tec tecVar = tecVarArr[0];
                    if (tecVar != null) {
                        tecVar.g3.O(true);
                    }
                    ix5Var.y0 = true;
                    return;
                }
                return;
            case 1:
                zh9 zh9Var2 = ii9Var.e;
                if (!zh9Var2.k.isEmpty()) {
                    zh9Var2.k.clear();
                    zh9Var2.p();
                    tec tecVar2 = tecVarArr[0];
                    if (tecVar2 != null) {
                        tecVar2.g3.O(true);
                    }
                    ix5Var.y0 = true;
                    return;
                }
                return;
            default:
                zh9 zh9Var3 = ii9Var.e;
                if (!zh9Var3.m.isEmpty()) {
                    zh9Var3.m.clear();
                    zh9Var3.p();
                    tec tecVar3 = tecVarArr[0];
                    if (tecVar3 != null) {
                        tecVar3.g3.O(true);
                    }
                    ix5Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
