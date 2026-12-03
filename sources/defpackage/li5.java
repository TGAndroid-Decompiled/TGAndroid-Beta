package defpackage;

import android.animation.ValueAnimator;
public final class li5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ni5 b;

    public li5(ni5 ni5Var, byte b) {
        this.a = b;
        this.b = ni5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        iw1 iw1Var;
        ru ruVar;
        byte b = this.a;
        ni5 ni5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ni5Var.x = floatValue;
                ni5Var.e.setTranslationY(floatValue * ol.M(48.0f));
                ni5Var.e.setPadding(0, 0, 0, (int) (ni5Var.x * ol.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ni5Var.F = floatValue2;
                ni5Var.n.setScaleX(ol.S1(0.95f, 1.0f, floatValue2));
                ni5Var.n.setScaleY(ol.S1(0.95f, 1.0f, ni5Var.F));
                js1 js1Var = ni5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                    ruVar.setScaleX(ol.S1(1.0f, 0.95f, ni5Var.F));
                    ni5Var.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, ni5Var.F));
                }
                ni5Var.h.setAlpha(ni5Var.F);
                return;
        }
    }
}
