package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class n18 implements Runnable {
    public final byte a = 1;
    public final rv7 b;
    public final nv7[] c;

    public n18(rv7 rv7Var, nv7[] nv7VarArr) {
        this.b = rv7Var;
        this.c = nv7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nv7[] nv7VarArr = this.c;
        rv7 rv7Var = this.b;
        switch (b) {
            case 0:
                nv7 nv7Var = nv7VarArr[0];
                if (nv7Var != null) {
                    rv7Var.n(nv7Var, 1);
                    nv7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(rv7Var, nv7VarArr);
                return;
        }
    }

    public n18(nv7[] nv7VarArr, rv7 rv7Var) {
        this.c = nv7VarArr;
        this.b = rv7Var;
    }
}
