package defpackage;

import android.view.View;
public final class auc implements zt3 {
    public final byte a;
    public final guc b;

    public auc(guc gucVar, byte b) {
        this.a = b;
        this.b = gucVar;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        guc gucVar = this.b;
        switch (b) {
            case 0:
                gucVar.C = f;
                gucVar.a.invalidate();
                return;
            case 1:
                gucVar.c0 = f;
                rl1 rl1Var = gucVar.a;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                gucVar.a0 = f;
                rl1 rl1Var2 = gucVar.a;
                rl1Var2.invalidate();
                if (rl1Var2.getParent() instanceof View) {
                    ((View) rl1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
