package defpackage;

import android.animation.ValueAnimator;
public final class le2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final jtb b;
    public final float c;
    public final boolean d;
    public final xe2 e;

    public le2(xe2 xe2Var, jtb jtbVar, float f, boolean z) {
        this.e = xe2Var;
        this.b = jtbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xe2 xe2Var = this.e;
        xe2Var.L1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && xe2Var.L1 > 0.5f) {
            this.a = true;
        }
    }
}
