package defpackage;

import android.animation.ValueAnimator;
public final class sf2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final qwb b;
    public final float c;
    public final boolean d;
    public final eg2 e;

    public sf2(eg2 eg2Var, qwb qwbVar, float f, boolean z) {
        this.e = eg2Var;
        this.b = qwbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eg2 eg2Var = this.e;
        eg2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && eg2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
