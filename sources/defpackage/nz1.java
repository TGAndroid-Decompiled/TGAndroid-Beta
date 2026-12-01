package defpackage;

import org.telegram.ui.Components.l;
public final class nz1 implements Runnable {
    public final byte a;
    public final l b;
    public final rz1 c;

    public nz1(l lVar, rz1 rz1Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = rz1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz1 rz1Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(rz1Var);
                return;
            case 1:
                lVar.removeView(rz1Var);
                return;
            case 2:
                lVar.removeView(rz1Var);
                if (lVar.a == rz1Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(rz1Var);
                if (lVar.b == rz1Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
