package defpackage;

import android.animation.ValueAnimator;
public final class qf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sf5 b;

    public qf5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jv1 jv1Var;
        fu fuVar;
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf5Var.x = floatValue;
                sf5Var.e.setTranslationY(floatValue * gl.M(48.0f));
                sf5Var.e.setPadding(0, 0, 0, (int) (sf5Var.x * gl.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf5Var.F = floatValue2;
                sf5Var.n.setScaleX(gl.S1(0.95f, 1.0f, floatValue2));
                sf5Var.n.setScaleY(gl.S1(0.95f, 1.0f, sf5Var.F));
                lr1 lr1Var = sf5Var.f;
                if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                    fuVar.setScaleX(gl.S1(1.0f, 0.95f, sf5Var.F));
                    sf5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, sf5Var.F));
                }
                sf5Var.h.setAlpha(sf5Var.F);
                return;
        }
    }
}
