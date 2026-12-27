package defpackage;

import android.view.View;
public final class pve implements Runnable {
    public final byte a;
    public final tve b;

    public pve(tve tveVar, byte b) {
        this.a = b;
        this.b = tveVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tve tveVar = this.b;
        switch (b) {
            case 0:
                jk2 jk2Var = tveVar.a;
                if (jk2Var.getParent() instanceof View) {
                    ((View) jk2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                tveVar.v();
                return;
        }
    }
}
