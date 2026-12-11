package defpackage;

import android.content.Context;
public final class ts1 extends rf2 {
    public final hw1 f;

    public ts1(hw1 hw1Var, Context context) {
        super(context);
        this.f = hw1Var;
    }

    @Override
    public final void a(boolean z) {
        hw1 hw1Var = this.f;
        hw1Var.G5();
        hw1Var.E5();
        hw1Var.H5();
        hw1Var.I5();
        nt1 nt1Var = hw1Var.Zb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(hw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            hw1Var.ga = true;
            hw1Var.Tc();
            return;
        }
        hw1Var.O7();
    }
}
