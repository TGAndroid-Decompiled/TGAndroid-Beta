package defpackage;

import android.content.Context;
public final class ps1 extends of2 {
    public final yv1 f;

    public ps1(yv1 yv1Var, Context context) {
        super(context);
        this.f = yv1Var;
    }

    @Override
    public final void a(boolean z) {
        yv1 yv1Var = this.f;
        yv1Var.M5();
        yv1Var.K5();
        yv1Var.N5();
        yv1Var.O5();
        it1 it1Var = yv1Var.fc;
        if (it1Var != null) {
            it1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
        }
        if (z) {
            yv1Var.ma = true;
            yv1Var.hd();
            return;
        }
        yv1Var.W7();
    }
}
