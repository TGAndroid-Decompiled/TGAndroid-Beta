package defpackage;

import android.view.View;
public final class gzc implements qv3 {
    public final byte a;
    public final mzc b;

    public gzc(mzc mzcVar, byte b) {
        this.a = b;
        this.b = mzcVar;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                mzcVar.C = f;
                mzcVar.a.invalidate();
                return;
            case 1:
                mzcVar.c0 = f;
                li2 li2Var = mzcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                mzcVar.a0 = f;
                li2 li2Var2 = mzcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
