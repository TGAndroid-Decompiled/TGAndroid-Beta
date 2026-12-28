package defpackage;

import org.telegram.ui.Components.l;
public final class b02 implements Runnable {
    public final byte a;
    public final l b;
    public final ym5 c;

    public b02(l lVar, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ym5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ym5Var);
                if (lVar.b == ym5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(ym5Var);
                if (lVar.b == ym5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(ym5Var);
                return;
        }
    }
}
