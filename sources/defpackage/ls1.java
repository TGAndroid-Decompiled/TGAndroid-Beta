package defpackage;

import android.content.Context;
public final class ls1 extends kf2 {
    public final cw1 f;

    public ls1(cw1 cw1Var, Context context) {
        super(context);
        this.f = cw1Var;
    }

    @Override
    public final void a(boolean z) {
        cw1 cw1Var = this.f;
        cw1Var.F5();
        cw1Var.D5();
        cw1Var.G5();
        cw1Var.H5();
        it1 it1Var = cw1Var.Qb;
        if (it1Var != null) {
            it1Var.setTranslationY(cw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            cw1Var.ca = true;
            cw1Var.Qc();
            return;
        }
        cw1Var.N7();
    }
}
