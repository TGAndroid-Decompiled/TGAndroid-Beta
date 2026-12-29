package defpackage;

import org.telegram.ui.Components.l;
public final class b02 implements Runnable {
    public final byte a;
    public final l b;
    public final h02 c;

    public b02(l lVar, h02 h02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = h02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h02 h02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(h02Var);
                if (lVar.a == h02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(h02Var);
                return;
        }
    }
}
