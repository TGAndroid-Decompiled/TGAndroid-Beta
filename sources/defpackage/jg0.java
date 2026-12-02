package defpackage;

import android.animation.ValueAnimator;
public final class jg0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mg0 b;

    public jg0(mg0 mg0Var, byte b) {
        this.a = b;
        this.b = mg0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mg0 mg0Var = this.b;
        switch (b) {
            case 0:
                mg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0Var.I = true;
                mg0Var.invalidate();
                return;
            case 1:
                mg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0Var.I = true;
                mg0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0Var.w0 = floatValue;
                mg0Var.u0.setAlpha(floatValue);
                mg0Var.invalidate();
                return;
        }
    }
}
