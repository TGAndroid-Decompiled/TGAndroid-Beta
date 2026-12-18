package defpackage;

import android.content.Context;
public final class lt1 extends dh2 {
    public final zw1 f;

    public lt1(zw1 zw1Var, Context context) {
        super(context);
        this.f = zw1Var;
    }

    @Override
    public final void a(boolean z) {
        zw1 zw1Var = this.f;
        zw1Var.L5();
        zw1Var.J5();
        zw1Var.M5();
        zw1Var.N5();
        fu1 fu1Var = zw1Var.cc;
        if (fu1Var != null) {
            fu1Var.setTranslationY(zw1Var.Z9 + getCurrentHeight());
        }
        if (z) {
            zw1Var.ja = true;
            zw1Var.Xc();
            return;
        }
        zw1Var.R7();
    }
}
