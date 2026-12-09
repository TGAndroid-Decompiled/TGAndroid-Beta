package defpackage;

import android.view.View;
public final class nxc implements cv3 {
    public final byte a;
    public final txc b;

    public nxc(txc txcVar, byte b) {
        this.a = b;
        this.b = txcVar;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        txc txcVar = this.b;
        switch (b) {
            case 0:
                txcVar.C = f;
                txcVar.a.invalidate();
                return;
            case 1:
                txcVar.c0 = f;
                pm1 pm1Var = txcVar.a;
                pm1Var.invalidate();
                if (pm1Var.getParent() instanceof View) {
                    ((View) pm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                txcVar.a0 = f;
                pm1 pm1Var2 = txcVar.a;
                pm1Var2.invalidate();
                if (pm1Var2.getParent() instanceof View) {
                    ((View) pm1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
