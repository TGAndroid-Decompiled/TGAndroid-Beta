package defpackage;

import android.animation.ValueAnimator;
public final class mh2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final l9c b;
    public final float c;
    public final boolean d;
    public final yh2 e;

    public mh2(yh2 yh2Var, l9c l9cVar, float f, boolean z) {
        this.e = yh2Var;
        this.b = l9cVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        yh2 yh2Var = this.e;
        yh2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && yh2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
