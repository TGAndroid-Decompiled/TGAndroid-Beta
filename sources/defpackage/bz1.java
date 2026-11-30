package defpackage;

import org.telegram.ui.Components.l;
public final class bz1 implements Runnable {
    public final byte a;
    public final l b;
    public final gz1 c;

    public bz1(l lVar, gz1 gz1Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = gz1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gz1 gz1Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(gz1Var);
                return;
            case 1:
                lVar.removeView(gz1Var);
                return;
            case 2:
                lVar.removeView(gz1Var);
                if (lVar.a == gz1Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(gz1Var);
                if (lVar.b == gz1Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}
