package defpackage;

import android.view.View;
public final class pxc implements Runnable {
    public final byte a;
    public final txc b;

    public pxc(txc txcVar, byte b) {
        this.a = b;
        this.b = txcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        txc txcVar = this.b;
        switch (b) {
            case 0:
                pm1 pm1Var = txcVar.a;
                if (pm1Var.getParent() instanceof View) {
                    ((View) pm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                txcVar.p();
                return;
        }
    }
}
