package defpackage;

import android.view.View;
public final class mwc implements uu3 {
    public final byte a;
    public final twc b;

    public mwc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                twcVar.C = f;
                twcVar.a.invalidate();
                return;
            case 1:
                twcVar.c0 = f;
                em1 em1Var = twcVar.a;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                twcVar.a0 = f;
                em1 em1Var2 = twcVar.a;
                em1Var2.invalidate();
                if (em1Var2.getParent() instanceof View) {
                    ((View) em1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
