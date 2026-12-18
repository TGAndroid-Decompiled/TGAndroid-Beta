package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class et9 implements Runnable {
    public final byte a = 1;
    public final ht9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final yvc[] d;

    public et9(ht9 ht9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, yvc[] yvcVarArr) {
        this.b = ht9Var;
        this.c = tL_starGiftUnique;
        this.d = yvcVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc[] yvcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                kq1 kq1Var = ht9Var.d2;
                if (kq1Var != null) {
                    yvcVarArr[0] = (yvc) kq1Var.a(tL_starGiftUnique);
                }
                ht9Var.dismiss();
                return;
            default:
                ht9Var.S1.c.s(tL_starGiftUnique);
                yvc yvcVar = yvcVarArr[0];
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public et9(ht9 ht9Var, yvc[] yvcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = ht9Var;
        this.d = yvcVarArr;
        this.c = tL_starGiftUnique;
    }
}
