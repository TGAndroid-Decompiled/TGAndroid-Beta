package defpackage;

import android.view.View;
public final class r2d implements sv3 {
    public final byte a;
    public final x2d b;

    public r2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                x2dVar.C = f;
                x2dVar.a.invalidate();
                return;
            case 1:
                x2dVar.c0 = f;
                li2 li2Var = x2dVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                x2dVar.a0 = f;
                li2 li2Var2 = x2dVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
