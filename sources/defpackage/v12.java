package defpackage;

import org.telegram.ui.Components.l;
public final class v12 implements Runnable {
    public final byte a;
    public final l b;
    public final b22 c;

    public v12(l lVar, b22 b22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = b22Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b22 b22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(b22Var);
                if (lVar.a == b22Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(b22Var);
                return;
        }
    }
}
