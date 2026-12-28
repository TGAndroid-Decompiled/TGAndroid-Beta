package defpackage;

import android.view.View;
public final class cmf implements Runnable {
    public final byte a;
    public final gmf b;

    public cmf(gmf gmfVar, byte b) {
        this.a = b;
        this.b = gmfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gmf gmfVar = this.b;
        switch (b) {
            case 0:
                wh2 wh2Var = gmfVar.a;
                if (wh2Var.getParent() instanceof View) {
                    ((View) wh2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                gmfVar.v();
                return;
        }
    }
}
