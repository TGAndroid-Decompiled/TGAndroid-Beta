package defpackage;

import android.animation.ValueAnimator;
public final class me2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final rub b;
    public final float c;
    public final boolean d;
    public final ye2 e;

    public me2(ye2 ye2Var, rub rubVar, float f, boolean z) {
        this.e = ye2Var;
        this.b = rubVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ye2 ye2Var = this.e;
        ye2Var.L1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && ye2Var.L1 > 0.5f) {
            this.a = true;
        }
    }
}
