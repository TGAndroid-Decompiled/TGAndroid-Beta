package defpackage;

import org.telegram.ui.Components.l;
public final class c02 implements Runnable {
    public final byte a;
    public final l b;
    public final an5 c;

    public c02(l lVar, an5 an5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = an5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an5 an5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(an5Var);
                if (lVar.b == an5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(an5Var);
                if (lVar.b == an5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(an5Var);
                return;
        }
    }
}
