package defpackage;

import android.animation.ValueAnimator;
public final class ag2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final dzb b;
    public final float c;
    public final boolean d;
    public final mg2 e;

    public ag2(mg2 mg2Var, dzb dzbVar, float f, boolean z) {
        this.e = mg2Var;
        this.b = dzbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        mg2 mg2Var = this.e;
        mg2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && mg2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
