package defpackage;

import android.animation.ValueAnimator;
public final class jg2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final v0c b;
    public final float c;
    public final boolean d;
    public final vg2 e;

    public jg2(vg2 vg2Var, v0c v0cVar, float f, boolean z) {
        this.e = vg2Var;
        this.b = v0cVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        vg2 vg2Var = this.e;
        vg2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && vg2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
