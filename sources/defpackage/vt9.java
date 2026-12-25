package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class vt9 implements Runnable {
    public final byte a = 1;
    public final yt9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final cxc[] d;

    public vt9(yt9 yt9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, cxc[] cxcVarArr) {
        this.b = yt9Var;
        this.c = tL_starGiftUnique;
        this.d = cxcVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxc[] cxcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        yt9 yt9Var = this.b;
        switch (b) {
            case 0:
                er1 er1Var = yt9Var.d2;
                if (er1Var != null) {
                    cxcVarArr[0] = (cxc) er1Var.a(tL_starGiftUnique);
                }
                yt9Var.dismiss();
                return;
            default:
                yt9Var.S1.d.s(tL_starGiftUnique);
                cxc cxcVar = cxcVarArr[0];
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public vt9(yt9 yt9Var, cxc[] cxcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = yt9Var;
        this.d = cxcVarArr;
        this.c = tL_starGiftUnique;
    }
}
