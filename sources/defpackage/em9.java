package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class em9 implements Runnable {
    public final byte a = 1;
    public final hm9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final zmc[] d;

    public em9(hm9 hm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, zmc[] zmcVarArr) {
        this.b = hm9Var;
        this.c = tL_starGiftUnique;
        this.d = zmcVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zmc[] zmcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = hm9Var.a2;
                if (op1Var != null) {
                    zmcVarArr[0] = (zmc) op1Var.a(tL_starGiftUnique);
                }
                hm9Var.dismiss();
                return;
            default:
                hm9Var.P1.c.s(tL_starGiftUnique);
                zmc zmcVar = zmcVarArr[0];
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public em9(hm9 hm9Var, zmc[] zmcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = hm9Var;
        this.d = zmcVarArr;
        this.c = tL_starGiftUnique;
    }
}
