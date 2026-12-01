package defpackage;

import android.animation.ValueAnimator;
public final class ff2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final yvb b;
    public final float c;
    public final boolean d;
    public final rf2 e;

    public ff2(rf2 rf2Var, yvb yvbVar, float f, boolean z) {
        this.e = rf2Var;
        this.b = yvbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        rf2 rf2Var = this.e;
        rf2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && rf2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
