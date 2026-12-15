package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class gm9 implements Runnable {
    public final byte a = 1;
    public final jm9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final cnc[] d;

    public gm9(jm9 jm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, cnc[] cncVarArr) {
        this.b = jm9Var;
        this.c = tL_starGiftUnique;
        this.d = cncVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cnc[] cncVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        jm9 jm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = jm9Var.a2;
                if (op1Var != null) {
                    cncVarArr[0] = (cnc) op1Var.a(tL_starGiftUnique);
                }
                jm9Var.dismiss();
                return;
            default:
                jm9Var.P1.c.s(tL_starGiftUnique);
                cnc cncVar = cncVarArr[0];
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public gm9(jm9 jm9Var, cnc[] cncVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = jm9Var;
        this.d = cncVarArr;
        this.c = tL_starGiftUnique;
    }
}
