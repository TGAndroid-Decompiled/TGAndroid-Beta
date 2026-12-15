package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class dm9 implements Runnable {
    public final byte a = 1;
    public final gm9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final xmc[] d;

    public dm9(gm9 gm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, xmc[] xmcVarArr) {
        this.b = gm9Var;
        this.c = tL_starGiftUnique;
        this.d = xmcVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xmc[] xmcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = gm9Var.a2;
                if (op1Var != null) {
                    xmcVarArr[0] = (xmc) op1Var.a(tL_starGiftUnique);
                }
                gm9Var.dismiss();
                return;
            default:
                gm9Var.P1.c.s(tL_starGiftUnique);
                xmc xmcVar = xmcVarArr[0];
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public dm9(gm9 gm9Var, xmc[] xmcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = gm9Var;
        this.d = xmcVarArr;
        this.c = tL_starGiftUnique;
    }
}
