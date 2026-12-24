package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class do9 implements Runnable {
    public final byte a = 1;
    public final go9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final cqc[] d;

    public do9(go9 go9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, cqc[] cqcVarArr) {
        this.b = go9Var;
        this.c = tL_starGiftUnique;
        this.d = cqcVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cqc[] cqcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        go9 go9Var = this.b;
        switch (b) {
            case 0:
                lp1 lp1Var = go9Var.a2;
                if (lp1Var != null) {
                    cqcVarArr[0] = (cqc) lp1Var.a(tL_starGiftUnique);
                }
                go9Var.dismiss();
                return;
            default:
                go9Var.P1.d.s(tL_starGiftUnique);
                cqc cqcVar = cqcVarArr[0];
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public do9(go9 go9Var, cqc[] cqcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = go9Var;
        this.d = cqcVarArr;
        this.c = tL_starGiftUnique;
    }
}
