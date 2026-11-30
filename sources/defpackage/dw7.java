package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class dw7 implements Runnable {
    public final byte a = 1;
    public final lq7 b;
    public final hq7[] c;

    public dw7(lq7 lq7Var, hq7[] hq7VarArr) {
        this.b = lq7Var;
        this.c = hq7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq7[] hq7VarArr = this.c;
        lq7 lq7Var = this.b;
        switch (b) {
            case 0:
                hq7 hq7Var = hq7VarArr[0];
                if (hq7Var != null) {
                    lq7Var.n(hq7Var, 1);
                    hq7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(lq7Var, hq7VarArr);
                return;
        }
    }

    public dw7(hq7[] hq7VarArr, lq7 lq7Var) {
        this.c = hq7VarArr;
        this.b = lq7Var;
    }
}
