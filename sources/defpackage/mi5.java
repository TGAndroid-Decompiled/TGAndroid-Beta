package defpackage;

import android.animation.ValueAnimator;
public final class mi5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oi5 b;

    public mi5(oi5 oi5Var, byte b) {
        this.a = b;
        this.b = oi5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        iw1 iw1Var;
        ru ruVar;
        byte b = this.a;
        oi5 oi5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi5Var.x = floatValue;
                oi5Var.e.setTranslationY(floatValue * ol.M(48.0f));
                oi5Var.e.setPadding(0, 0, 0, (int) (oi5Var.x * ol.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi5Var.F = floatValue2;
                oi5Var.n.setScaleX(ol.S1(0.95f, 1.0f, floatValue2));
                oi5Var.n.setScaleY(ol.S1(0.95f, 1.0f, oi5Var.F));
                js1 js1Var = oi5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                    ruVar.setScaleX(ol.S1(1.0f, 0.95f, oi5Var.F));
                    oi5Var.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, oi5Var.F));
                }
                oi5Var.h.setAlpha(oi5Var.F);
                return;
        }
    }
}
