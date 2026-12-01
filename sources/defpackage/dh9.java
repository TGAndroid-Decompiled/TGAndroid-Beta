package defpackage;
public final class dh9 implements Runnable {
    public final byte a;
    public final ii9 b;
    public final vec[] c;
    public final hx5 d;

    public dh9(ii9 ii9Var, vec[] vecVarArr, hx5 hx5Var, byte b) {
        this.a = b;
        this.b = ii9Var;
        this.c = vecVarArr;
        this.d = hx5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hx5 hx5Var = this.d;
        vec[] vecVarArr = this.c;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                zh9 zh9Var = ii9Var.e;
                if (!zh9Var.l.isEmpty()) {
                    zh9Var.l.clear();
                    zh9Var.p();
                    vec vecVar = vecVarArr[0];
                    if (vecVar != null) {
                        vecVar.g3.O(true);
                    }
                    hx5Var.y0 = true;
                    return;
                }
                return;
            case 1:
                zh9 zh9Var2 = ii9Var.e;
                if (!zh9Var2.k.isEmpty()) {
                    zh9Var2.k.clear();
                    zh9Var2.p();
                    vec vecVar2 = vecVarArr[0];
                    if (vecVar2 != null) {
                        vecVar2.g3.O(true);
                    }
                    hx5Var.y0 = true;
                    return;
                }
                return;
            default:
                zh9 zh9Var3 = ii9Var.e;
                if (!zh9Var3.m.isEmpty()) {
                    zh9Var3.m.clear();
                    zh9Var3.p();
                    vec vecVar3 = vecVarArr[0];
                    if (vecVar3 != null) {
                        vecVar3.g3.O(true);
                    }
                    hx5Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
