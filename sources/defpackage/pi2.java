package defpackage;

import android.animation.ValueAnimator;
public final class pi2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final nbc b;
    public final float c;
    public final boolean d;
    public final cj2 e;

    public pi2(cj2 cj2Var, nbc nbcVar, float f, boolean z) {
        this.e = cj2Var;
        this.b = nbcVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        cj2 cj2Var = this.e;
        cj2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && cj2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
