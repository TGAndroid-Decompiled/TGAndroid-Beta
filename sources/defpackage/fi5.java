package defpackage;

import android.animation.ValueAnimator;
public final class fi5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hi5 b;

    public fi5(hi5 hi5Var, byte b) {
        this.a = b;
        this.b = hi5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hh1 hh1Var;
        pv pvVar;
        byte b = this.a;
        hi5 hi5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.x = floatValue;
                hi5Var.e.setTranslationY(floatValue * pm.M(48.0f));
                hi5Var.e.setPadding(0, 0, 0, (int) (hi5Var.x * pm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.I = floatValue2;
                hi5Var.n.setScaleX(pm.V1(0.95f, 1.0f, floatValue2));
                hi5Var.n.setScaleY(pm.V1(0.95f, 1.0f, hi5Var.I));
                ur1 ur1Var = hi5Var.f;
                if (ur1Var != null && (hh1Var = ur1Var.a) != null && (pvVar = hh1Var.e4) != null) {
                    pvVar.setScaleX(pm.V1(1.0f, 0.95f, hi5Var.I));
                    hi5Var.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, hi5Var.I));
                }
                hi5Var.h.setAlpha(hi5Var.I);
                return;
        }
    }
}
