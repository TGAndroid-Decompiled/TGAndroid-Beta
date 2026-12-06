package defpackage;

import org.telegram.ui.Components.l;
public final class f02 implements Runnable {
    public final byte a;
    public final l b;
    public final j02 c;

    public f02(l lVar, j02 j02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = j02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j02 j02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(j02Var);
                return;
            case 1:
                lVar.removeView(j02Var);
                return;
            case 2:
                lVar.removeView(j02Var);
                if (lVar.a == j02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(j02Var);
                if (lVar.b == j02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
