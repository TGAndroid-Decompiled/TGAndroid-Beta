package defpackage;

import org.telegram.ui.Components.l;
public final class d22 implements Runnable {
    public final byte a;
    public final l b;
    public final ws5 c;

    public d22(l lVar, ws5 ws5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ws5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws5 ws5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ws5Var);
                if (lVar.b == ws5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(ws5Var);
                if (lVar.b == ws5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(ws5Var);
                return;
        }
    }
}
