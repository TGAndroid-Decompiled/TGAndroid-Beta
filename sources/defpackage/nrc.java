package defpackage;

import android.view.View;
public final class nrc implements at3 {
    public final byte a;
    public final trc b;

    public nrc(trc trcVar, byte b) {
        this.a = b;
        this.b = trcVar;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        trc trcVar = this.b;
        switch (b) {
            case 0:
                trcVar.C = f;
                trcVar.a.invalidate();
                return;
            case 1:
                trcVar.c0 = f;
                fl1 fl1Var = trcVar.a;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                trcVar.a0 = f;
                fl1 fl1Var2 = trcVar.a;
                fl1Var2.invalidate();
                if (fl1Var2.getParent() instanceof View) {
                    ((View) fl1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
