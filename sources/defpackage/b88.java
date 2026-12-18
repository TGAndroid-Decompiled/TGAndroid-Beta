package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class b88 implements Runnable {
    public final byte a = 1;
    public final v18 b;
    public final r18[] c;

    public b88(v18 v18Var, r18[] r18VarArr) {
        this.b = v18Var;
        this.c = r18VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r18[] r18VarArr = this.c;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                r18 r18Var = r18VarArr[0];
                if (r18Var != null) {
                    v18Var.n(r18Var, 1);
                    r18VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(v18Var, r18VarArr);
                return;
        }
    }

    public b88(r18[] r18VarArr, v18 v18Var) {
        this.c = r18VarArr;
        this.b = v18Var;
    }
}
