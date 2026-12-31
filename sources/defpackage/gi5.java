package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final hi5 c;

    public gi5(hi5 hi5Var, boolean z, byte b) {
        this.a = b;
        this.c = hi5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hh1 hh1Var;
        pv pvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        hi5 hi5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                hi5Var.x = f;
                hi5Var.e.setTranslationY(f * pm.M(48.0f));
                hi5Var.e.setPadding(0, 0, 0, (int) (hi5Var.x * pm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                hi5Var.I = f;
                hi5Var.n.setScaleX(pm.V1(0.95f, 1.0f, f));
                hi5Var.n.setScaleY(pm.V1(0.95f, 1.0f, hi5Var.I));
                ur1 ur1Var = hi5Var.f;
                if (ur1Var != null && (hh1Var = ur1Var.a) != null && (pvVar = hh1Var.e4) != null) {
                    pvVar.setScaleX(pm.V1(1.0f, 0.95f, hi5Var.I));
                    hi5Var.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, hi5Var.I));
                }
                hi5Var.h.setAlpha(hi5Var.I);
                if (!z) {
                    hi5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
