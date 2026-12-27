package defpackage;

import android.animation.ValueAnimator;
public final class cd1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jd1 b;

    public cd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jd1Var.d0 = floatValue;
                jd1Var.b.setAlpha(1.0f - floatValue);
                if (jd1Var.b0 == 3) {
                    jd1Var.c.setAlpha(1.0f - jd1Var.d0);
                }
                jd1Var.w.setAlpha(1.0f - jd1Var.d0);
                jd1Var.y = (jd1Var.d0 * 0.25f) + 0.5f;
                jd1Var.fragmentView.invalidate();
                return;
            default:
                jd1Var.w.invalidate();
                return;
        }
    }
}
