package defpackage;

import android.content.Context;
public final class ks1 extends ze2 {
    public final zv1 f;

    public ks1(zv1 zv1Var, Context context) {
        super(context);
        this.f = zv1Var;
    }

    @Override
    public final void a(boolean z) {
        zv1 zv1Var = this.f;
        zv1Var.F5();
        zv1Var.D5();
        zv1Var.G5();
        zv1Var.H5();
        gt1 gt1Var = zv1Var.Nb;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.U9 + getCurrentHeight());
        }
        if (z) {
            zv1Var.ba = true;
            zv1Var.Sc();
            return;
        }
        zv1Var.O7();
    }
}
