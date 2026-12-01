package defpackage;

import android.animation.ValueAnimator;
public final class rh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final th5 b;

    public rh5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vv1 vv1Var;
        eu euVar;
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th5Var.x = floatValue;
                th5Var.e.setTranslationY(floatValue * gl.M(48.0f));
                th5Var.e.setPadding(0, 0, 0, (int) (th5Var.x * gl.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th5Var.F = floatValue2;
                th5Var.n.setScaleX(gl.S1(0.95f, 1.0f, floatValue2));
                th5Var.n.setScaleY(gl.S1(0.95f, 1.0f, th5Var.F));
                wr1 wr1Var = th5Var.f;
                if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                    euVar.setScaleX(gl.S1(1.0f, 0.95f, th5Var.F));
                    th5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, th5Var.F));
                }
                th5Var.h.setAlpha(th5Var.F);
                return;
        }
    }
}
