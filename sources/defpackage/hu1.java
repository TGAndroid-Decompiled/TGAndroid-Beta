package defpackage;

import android.content.Context;
public final class hu1 extends ei2 {
    public final wx1 f;

    public hu1(wx1 wx1Var, Context context) {
        super(context);
        this.f = wx1Var;
    }

    @Override
    public final void a(boolean z) {
        wx1 wx1Var = this.f;
        wx1Var.L5();
        wx1Var.J5();
        wx1Var.M5();
        wx1Var.N5();
        bv1 bv1Var = wx1Var.ec;
        if (bv1Var != null) {
            bv1Var.setTranslationY(wx1Var.ba + getCurrentHeight());
        }
        if (z) {
            wx1Var.la = true;
            wx1Var.ed();
            return;
        }
        wx1Var.T7();
    }
}
