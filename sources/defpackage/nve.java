package defpackage;

import android.view.View;
public final class nve implements gz3 {
    public final byte a;
    public final tve b;

    public nve(tve tveVar, byte b) {
        this.a = b;
        this.b = tveVar;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        tve tveVar = this.b;
        switch (b) {
            case 0:
                tveVar.C = f;
                tveVar.a.invalidate();
                return;
            case 1:
                tveVar.c0 = f;
                jk2 jk2Var = tveVar.a;
                jk2Var.invalidate();
                if (jk2Var.getParent() instanceof View) {
                    ((View) jk2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                tveVar.a0 = f;
                jk2 jk2Var2 = tveVar.a;
                jk2Var2.invalidate();
                if (jk2Var2.getParent() instanceof View) {
                    ((View) jk2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
