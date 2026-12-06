package defpackage;
public final class kj9 implements Runnable {
    public final byte a;
    public final pk9 b;
    public final mhc[] c;
    public final sy5 d;

    public kj9(pk9 pk9Var, mhc[] mhcVarArr, sy5 sy5Var, byte b) {
        this.a = b;
        this.b = pk9Var;
        this.c = mhcVarArr;
        this.d = sy5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy5 sy5Var = this.d;
        mhc[] mhcVarArr = this.c;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = pk9Var.e;
                if (!gk9Var.l.isEmpty()) {
                    gk9Var.l.clear();
                    gk9Var.p();
                    mhc mhcVar = mhcVarArr[0];
                    if (mhcVar != null) {
                        mhcVar.h3.O(true);
                    }
                    sy5Var.G0 = true;
                    return;
                }
                return;
            case 1:
                gk9 gk9Var2 = pk9Var.e;
                if (!gk9Var2.k.isEmpty()) {
                    gk9Var2.k.clear();
                    gk9Var2.p();
                    mhc mhcVar2 = mhcVarArr[0];
                    if (mhcVar2 != null) {
                        mhcVar2.h3.O(true);
                    }
                    sy5Var.G0 = true;
                    return;
                }
                return;
            default:
                gk9 gk9Var3 = pk9Var.e;
                if (!gk9Var3.m.isEmpty()) {
                    gk9Var3.m.clear();
                    gk9Var3.p();
                    mhc mhcVar3 = mhcVarArr[0];
                    if (mhcVar3 != null) {
                        mhcVar3.h3.O(true);
                    }
                    sy5Var.G0 = true;
                    return;
                }
                return;
        }
    }
}
