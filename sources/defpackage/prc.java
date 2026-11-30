package defpackage;

import android.view.View;
public final class prc implements Runnable {
    public final byte a;
    public final trc b;

    public prc(trc trcVar, byte b) {
        this.a = b;
        this.b = trcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        trc trcVar = this.b;
        switch (b) {
            case 0:
                fl1 fl1Var = trcVar.a;
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                trcVar.p();
                return;
        }
    }
}
