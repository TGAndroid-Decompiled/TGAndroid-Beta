package defpackage;

import android.view.View;
public final class exc implements av3 {
    public final byte a;
    public final kxc b;

    public exc(kxc kxcVar, byte b) {
        this.a = b;
        this.b = kxcVar;
    }

    @Override
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        kxc kxcVar = this.b;
        switch (b) {
            case 0:
                kxcVar.C = f;
                kxcVar.a.invalidate();
                return;
            case 1:
                kxcVar.c0 = f;
                mm1 mm1Var = kxcVar.a;
                mm1Var.invalidate();
                if (mm1Var.getParent() instanceof View) {
                    ((View) mm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                kxcVar.a0 = f;
                mm1 mm1Var2 = kxcVar.a;
                mm1Var2.invalidate();
                if (mm1Var2.getParent() instanceof View) {
                    ((View) mm1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
