package defpackage;

import android.animation.ValueAnimator;
public final class ni2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final eac b;
    public final float c;
    public final boolean d;
    public final aj2 e;

    public ni2(aj2 aj2Var, eac eacVar, float f, boolean z) {
        this.e = aj2Var;
        this.b = eacVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        aj2 aj2Var = this.e;
        aj2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && aj2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
