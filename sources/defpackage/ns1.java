package defpackage;

import android.content.Context;
public final class ns1 extends ag2 {
    public final zv1 f;

    public ns1(zv1 zv1Var, Context context) {
        super(context);
        this.f = zv1Var;
    }

    @Override
    public final void a(boolean z) {
        zv1 zv1Var = this.f;
        zv1Var.E5();
        zv1Var.C5();
        zv1Var.F5();
        zv1Var.G5();
        gt1 gt1Var = zv1Var.bc;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.X9 + getCurrentHeight());
        }
        if (z) {
            zv1Var.ha = true;
            zv1Var.Uc();
            return;
        }
        zv1Var.L7();
    }
}
