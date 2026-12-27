package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class qu9 implements Runnable {
    public final byte a = 1;
    public final tu9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final qhe[] d;

    public qu9(tu9 tu9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, qhe[] qheVarArr) {
        this.b = tu9Var;
        this.c = tL_starGiftUnique;
        this.d = qheVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qhe[] qheVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                ar1 ar1Var = tu9Var.d2;
                if (ar1Var != null) {
                    qheVarArr[0] = (qhe) ar1Var.a(tL_starGiftUnique);
                }
                tu9Var.dismiss();
                return;
            default:
                tu9Var.S1.d.s(tL_starGiftUnique);
                qhe qheVar = qheVarArr[0];
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public qu9(tu9 tu9Var, qhe[] qheVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = tu9Var;
        this.d = qheVarArr;
        this.c = tL_starGiftUnique;
    }
}
