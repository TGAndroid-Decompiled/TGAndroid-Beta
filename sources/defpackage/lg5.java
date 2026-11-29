package defpackage;

import android.animation.ValueAnimator;
public final class lg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ng5 b;

    public lg5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gw1 gw1Var;
        fv fvVar;
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ng5Var.x = floatValue;
                ng5Var.e.setTranslationY(floatValue * hm.L(48.0f));
                ng5Var.e.setPadding(0, 0, 0, (int) (ng5Var.x * hm.L(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ng5Var.F = floatValue2;
                ng5Var.n.setScaleX(hm.R1(0.95f, 1.0f, floatValue2));
                ng5Var.n.setScaleY(hm.R1(0.95f, 1.0f, ng5Var.F));
                js1 js1Var = ng5Var.f;
                if (js1Var != null && (gw1Var = js1Var.a) != null && (fvVar = gw1Var.a4) != null) {
                    fvVar.setScaleX(hm.R1(1.0f, 0.95f, ng5Var.F));
                    ng5Var.f.a.a4.setScaleY(hm.R1(1.0f, 0.95f, ng5Var.F));
                }
                ng5Var.h.setAlpha(ng5Var.F);
                return;
        }
    }
}
