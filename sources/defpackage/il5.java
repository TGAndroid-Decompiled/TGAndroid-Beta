package defpackage;

import android.animation.ValueAnimator;
public final class il5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kl5 b;

    public il5(kl5 kl5Var, byte b) {
        this.a = b;
        this.b = kl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        wh1 wh1Var;
        ov ovVar;
        byte b = this.a;
        kl5 kl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kl5Var.x = floatValue;
                kl5Var.e.setTranslationY(floatValue * nm.M(48.0f));
                kl5Var.e.setPadding(0, 0, 0, (int) (kl5Var.x * nm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kl5Var.I = floatValue2;
                kl5Var.n.setScaleX(nm.V1(0.95f, 1.0f, floatValue2));
                kl5Var.n.setScaleY(nm.V1(0.95f, 1.0f, kl5Var.I));
                ps1 ps1Var = kl5Var.f;
                if (ps1Var != null && (wh1Var = ps1Var.a) != null && (ovVar = wh1Var.e4) != null) {
                    ovVar.setScaleX(nm.V1(1.0f, 0.95f, kl5Var.I));
                    kl5Var.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, kl5Var.I));
                }
                kl5Var.h.setAlpha(kl5Var.I);
                return;
        }
    }
}
