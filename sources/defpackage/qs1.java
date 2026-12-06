package defpackage;

import android.content.Context;
public final class qs1 extends of2 {
    public final gw1 f;

    public qs1(gw1 gw1Var, Context context) {
        super(context);
        this.f = gw1Var;
    }

    @Override
    public final void a(boolean z) {
        gw1 gw1Var = this.f;
        gw1Var.F5();
        gw1Var.D5();
        gw1Var.G5();
        gw1Var.H5();
        mt1 mt1Var = gw1Var.Vb;
        if (mt1Var != null) {
            mt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            gw1Var.ca = true;
            gw1Var.Sc();
            return;
        }
        gw1Var.N7();
    }
}
