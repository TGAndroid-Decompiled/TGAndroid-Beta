package defpackage;

import org.telegram.ui.Components.l;
public final class a02 implements Runnable {
    public final byte a;
    public final l b;
    public final g02 c;

    public a02(l lVar, g02 g02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = g02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g02 g02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(g02Var);
                if (lVar.a == g02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(g02Var);
                return;
        }
    }
}
