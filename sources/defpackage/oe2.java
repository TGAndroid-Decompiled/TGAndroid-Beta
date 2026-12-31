package defpackage;

import android.animation.ValueAnimator;
public final class oe2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final qxe b;
    public final float c;
    public final boolean d;
    public final we2 e;

    public oe2(we2 we2Var, qxe qxeVar, float f, boolean z) {
        this.e = we2Var;
        this.b = qxeVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        we2 we2Var = this.e;
        we2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && we2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
