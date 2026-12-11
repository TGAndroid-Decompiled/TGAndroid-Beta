package defpackage;

import org.telegram.ui.Components.l;
public final class f02 implements Runnable {
    public final byte a;
    public final l b;
    public final k02 c;

    public f02(l lVar, k02 k02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = k02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k02 k02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(k02Var);
                return;
            case 1:
                lVar.removeView(k02Var);
                return;
            case 2:
                lVar.removeView(k02Var);
                if (lVar.a == k02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(k02Var);
                if (lVar.b == k02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
