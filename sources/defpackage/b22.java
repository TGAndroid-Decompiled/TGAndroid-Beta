package defpackage;

import org.telegram.ui.Components.l;
public final class b22 implements Runnable {
    public final byte a;
    public final l b;
    public final ss5 c;

    public b22(l lVar, ss5 ss5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ss5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss5 ss5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ss5Var);
                if (lVar.b == ss5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(ss5Var);
                if (lVar.b == ss5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(ss5Var);
                return;
        }
    }
}
