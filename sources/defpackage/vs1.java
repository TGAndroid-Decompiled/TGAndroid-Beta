package defpackage;

import android.content.Context;
public final class vs1 extends sf2 {
    public final kw1 f;

    public vs1(kw1 kw1Var, Context context) {
        super(context);
        this.f = kw1Var;
    }

    @Override
    public final void a(boolean z) {
        kw1 kw1Var = this.f;
        kw1Var.F5();
        kw1Var.D5();
        kw1Var.G5();
        kw1Var.H5();
        qt1 qt1Var = kw1Var.Vb;
        if (qt1Var != null) {
            qt1Var.setTranslationY(kw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            kw1Var.ca = true;
            kw1Var.Sc();
            return;
        }
        kw1Var.N7();
    }
}
