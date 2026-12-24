package defpackage;

import org.telegram.ui.Components.l;
public final class c22 implements Runnable {
    public final byte a;
    public final l b;
    public final i22 c;

    public c22(l lVar, i22 i22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = i22Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i22 i22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(i22Var);
                if (lVar.a == i22Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(i22Var);
                return;
        }
    }
}
