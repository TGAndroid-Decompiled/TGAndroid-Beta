package defpackage;

import org.telegram.ui.Components.l;
public final class a02 implements Runnable {
    public final byte a;
    public final l b;
    public final e02 c;

    public a02(l lVar, e02 e02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = e02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e02 e02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(e02Var);
                return;
            case 1:
                lVar.removeView(e02Var);
                return;
            case 2:
                lVar.removeView(e02Var);
                if (lVar.a == e02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(e02Var);
                if (lVar.b == e02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
