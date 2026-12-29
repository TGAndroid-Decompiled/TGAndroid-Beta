package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class dn9 implements Runnable {
    public final byte a = 1;
    public final gn9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final ubf[] d;

    public dn9(gn9 gn9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, ubf[] ubfVarArr) {
        this.b = gn9Var;
        this.c = tL_starGiftUnique;
        this.d = ubfVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ubf[] ubfVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        gn9 gn9Var = this.b;
        switch (b) {
            case 0:
                tp1 tp1Var = gn9Var.d2;
                if (tp1Var != null) {
                    ubfVarArr[0] = (ubf) tp1Var.a(tL_starGiftUnique);
                }
                gn9Var.dismiss();
                return;
            default:
                gn9Var.S1.d.t(tL_starGiftUnique);
                ubf ubfVar = ubfVarArr[0];
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public dn9(gn9 gn9Var, ubf[] ubfVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = gn9Var;
        this.d = ubfVarArr;
        this.c = tL_starGiftUnique;
    }
}
