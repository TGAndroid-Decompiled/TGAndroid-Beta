package defpackage;

import android.view.View;
public final class upf implements gw3 {
    public final byte a;
    public final aqf b;

    public upf(aqf aqfVar, byte b) {
        this.a = b;
        this.b = aqfVar;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        aqf aqfVar = this.b;
        switch (b) {
            case 0:
                aqfVar.C = f;
                aqfVar.a.invalidate();
                return;
            case 1:
                aqfVar.c0 = f;
                xh2 xh2Var = aqfVar.a;
                xh2Var.invalidate();
                if (xh2Var.getParent() instanceof View) {
                    ((View) xh2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                aqfVar.a0 = f;
                xh2 xh2Var2 = aqfVar.a;
                xh2Var2.invalidate();
                if (xh2Var2.getParent() instanceof View) {
                    ((View) xh2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
