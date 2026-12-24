package defpackage;

import android.content.Context;
public final class ju1 extends gi2 {
    public final yx1 f;

    public ju1(yx1 yx1Var, Context context) {
        super(context);
        this.f = yx1Var;
    }

    @Override
    public final void a(boolean z) {
        yx1 yx1Var = this.f;
        yx1Var.L5();
        yx1Var.J5();
        yx1Var.M5();
        yx1Var.N5();
        dv1 dv1Var = yx1Var.ec;
        if (dv1Var != null) {
            dv1Var.setTranslationY(yx1Var.ba + getCurrentHeight());
        }
        if (z) {
            yx1Var.la = true;
            yx1Var.dd();
            return;
        }
        yx1Var.T7();
    }
}
