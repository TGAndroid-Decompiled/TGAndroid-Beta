package defpackage;

import android.view.View;
public final class izc implements rv3 {
    public final byte a;
    public final ozc b;

    public izc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                ozcVar.C = f;
                ozcVar.a.invalidate();
                return;
            case 1:
                ozcVar.c0 = f;
                li2 li2Var = ozcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                ozcVar.a0 = f;
                li2 li2Var2 = ozcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
