package defpackage;
public final class qh9 implements Runnable {
    public final byte a = 1;
    public final th9 b;
    public final nxc c;
    public final yjf[] d;

    public qh9(th9 th9Var, nxc nxcVar, yjf[] yjfVarArr) {
        this.b = th9Var;
        this.c = nxcVar;
        this.d = yjfVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjf[] yjfVarArr = this.d;
        nxc nxcVar = this.c;
        th9 th9Var = this.b;
        switch (b) {
            case 0:
                bp1 bp1Var = th9Var.d2;
                if (bp1Var != null) {
                    yjfVarArr[0] = (yjf) bp1Var.a(nxcVar);
                }
                th9Var.dismiss();
                return;
            default:
                th9Var.S1.d.t(nxcVar);
                yjf yjfVar = yjfVarArr[0];
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public qh9(th9 th9Var, yjf[] yjfVarArr, nxc nxcVar) {
        this.b = th9Var;
        this.d = yjfVarArr;
        this.c = nxcVar;
    }
}
