package defpackage;

import org.telegram.ui.Components.l;
public final class b02 implements Runnable {
    public final byte a;
    public final l b;
    public final f02 c;

    public b02(l lVar, f02 f02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = f02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f02 f02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(f02Var);
                return;
            case 1:
                lVar.removeView(f02Var);
                return;
            case 2:
                lVar.removeView(f02Var);
                if (lVar.a == f02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(f02Var);
                if (lVar.b == f02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
