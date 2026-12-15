package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class am9 implements Runnable {
    public final byte a = 1;
    public final dm9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final qmc[] d;

    public am9(dm9 dm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, qmc[] qmcVarArr) {
        this.b = dm9Var;
        this.c = tL_starGiftUnique;
        this.d = qmcVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc[] qmcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        dm9 dm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = dm9Var.a2;
                if (op1Var != null) {
                    qmcVarArr[0] = (qmc) op1Var.a(tL_starGiftUnique);
                }
                dm9Var.dismiss();
                return;
            default:
                dm9Var.P1.c.s(tL_starGiftUnique);
                qmc qmcVar = qmcVarArr[0];
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public am9(dm9 dm9Var, qmc[] qmcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = dm9Var;
        this.d = qmcVarArr;
        this.c = tL_starGiftUnique;
    }
}
