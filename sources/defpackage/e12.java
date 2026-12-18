package defpackage;

import org.telegram.ui.Components.l;
public final class e12 implements Runnable {
    public final byte a;
    public final l b;
    public final l12 c;

    public e12(l lVar, l12 l12Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = l12Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l12 l12Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(l12Var);
                if (lVar.a == l12Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(l12Var);
                return;
        }
    }
}
