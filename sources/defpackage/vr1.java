package defpackage;

import android.content.Context;
public final class vr1 extends fe2 {
    public final wu1 f;

    public vr1(wu1 wu1Var, Context context) {
        super(context);
        this.f = wu1Var;
    }

    @Override
    public final void a(boolean z) {
        wu1 wu1Var = this.f;
        wu1Var.M5();
        wu1Var.K5();
        wu1Var.N5();
        wu1Var.O5();
        ms1 ms1Var = wu1Var.fc;
        if (ms1Var != null) {
            ms1Var.setTranslationY(wu1Var.ca + getCurrentHeight());
        }
        if (z) {
            wu1Var.ma = true;
            wu1Var.jd();
            return;
        }
        wu1Var.W7();
    }
}
