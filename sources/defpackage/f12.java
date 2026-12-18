package defpackage;

import org.telegram.ui.Components.l;
public final class f12 implements Runnable {
    public final byte a;
    public final l b;
    public final pr5 c;

    public f12(l lVar, pr5 pr5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = pr5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pr5 pr5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(pr5Var);
                if (lVar.b == pr5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(pr5Var);
                if (lVar.b == pr5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(pr5Var);
                return;
        }
    }
}
