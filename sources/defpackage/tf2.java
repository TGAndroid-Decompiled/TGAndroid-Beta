package defpackage;

import android.animation.ValueAnimator;
public final class tf2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final qwb b;
    public final float c;
    public final boolean d;
    public final fg2 e;

    public tf2(fg2 fg2Var, qwb qwbVar, float f, boolean z) {
        this.e = fg2Var;
        this.b = qwbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fg2 fg2Var = this.e;
        fg2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && fg2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
