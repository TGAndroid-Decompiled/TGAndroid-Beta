package defpackage;

import android.view.View;
public final class kzc implements rv3 {
    public final byte a;
    public final qzc b;

    public kzc(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                qzcVar.C = f;
                qzcVar.a.invalidate();
                return;
            case 1:
                qzcVar.c0 = f;
                li2 li2Var = qzcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                qzcVar.a0 = f;
                li2 li2Var2 = qzcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
