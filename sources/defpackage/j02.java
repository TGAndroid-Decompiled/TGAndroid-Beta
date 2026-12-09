package defpackage;

import org.telegram.ui.Components.l;
public final class j02 implements Runnable {
    public final byte a;
    public final l b;
    public final n02 c;

    public j02(l lVar, n02 n02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = n02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n02 n02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(n02Var);
                return;
            case 1:
                lVar.removeView(n02Var);
                return;
            case 2:
                lVar.removeView(n02Var);
                if (lVar.a == n02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(n02Var);
                if (lVar.b == n02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
