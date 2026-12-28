package defpackage;

import android.view.View;
public final class amf implements fw3 {
    public final byte a;
    public final gmf b;

    public amf(gmf gmfVar, byte b) {
        this.a = b;
        this.b = gmfVar;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        gmf gmfVar = this.b;
        switch (b) {
            case 0:
                gmfVar.C = f;
                gmfVar.a.invalidate();
                return;
            case 1:
                gmfVar.c0 = f;
                wh2 wh2Var = gmfVar.a;
                wh2Var.invalidate();
                if (wh2Var.getParent() instanceof View) {
                    ((View) wh2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                gmfVar.a0 = f;
                wh2 wh2Var2 = gmfVar.a;
                wh2Var2.invalidate();
                if (wh2Var2.getParent() instanceof View) {
                    ((View) wh2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
