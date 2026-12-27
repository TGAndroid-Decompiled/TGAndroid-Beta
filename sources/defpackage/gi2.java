package defpackage;

import android.animation.ValueAnimator;
public final class gi2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final pud b;
    public final float c;
    public final boolean d;
    public final ti2 e;

    public gi2(ti2 ti2Var, pud pudVar, float f, boolean z) {
        this.e = ti2Var;
        this.b = pudVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ti2 ti2Var = this.e;
        ti2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && ti2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
