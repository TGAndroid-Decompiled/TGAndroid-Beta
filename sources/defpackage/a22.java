package defpackage;

import org.telegram.ui.Components.l;
public final class a22 implements Runnable {
    public final byte a;
    public final l b;
    public final g22 c;

    public a22(l lVar, g22 g22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = g22Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g22 g22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(g22Var);
                if (lVar.a == g22Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(g22Var);
                return;
        }
    }
}
