package defpackage;

import android.animation.ValueAnimator;
public final class ug5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wg5 b;

    public ug5(wg5 wg5Var, byte b) {
        this.a = b;
        this.b = wg5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jv1 jv1Var;
        fu fuVar;
        byte b = this.a;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg5Var.x = floatValue;
                wg5Var.e.setTranslationY(floatValue * hl.M(48.0f));
                wg5Var.e.setPadding(0, 0, 0, (int) (wg5Var.x * hl.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg5Var.F = floatValue2;
                wg5Var.n.setScaleX(hl.S1(0.95f, 1.0f, floatValue2));
                wg5Var.n.setScaleY(hl.S1(0.95f, 1.0f, wg5Var.F));
                lr1 lr1Var = wg5Var.f;
                if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                    fuVar.setScaleX(hl.S1(1.0f, 0.95f, wg5Var.F));
                    wg5Var.f.a.a4.setScaleY(hl.S1(1.0f, 0.95f, wg5Var.F));
                }
                wg5Var.h.setAlpha(wg5Var.F);
                return;
        }
    }
}
