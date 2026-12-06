package defpackage;

import android.view.View;
public final class twc implements yu3 {
    public final byte a;
    public final axc b;

    public twc(axc axcVar, byte b) {
        this.a = b;
        this.b = axcVar;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        axc axcVar = this.b;
        switch (b) {
            case 0:
                axcVar.C = f;
                axcVar.a.invalidate();
                return;
            case 1:
                axcVar.c0 = f;
                km1 km1Var = axcVar.a;
                km1Var.invalidate();
                if (km1Var.getParent() instanceof View) {
                    ((View) km1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                axcVar.a0 = f;
                km1 km1Var2 = axcVar.a;
                km1Var2.invalidate();
                if (km1Var2.getParent() instanceof View) {
                    ((View) km1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
