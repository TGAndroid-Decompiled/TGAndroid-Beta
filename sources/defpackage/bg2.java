package defpackage;

import android.animation.ValueAnimator;
public final class bg2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final hzb b;
    public final float c;
    public final boolean d;
    public final ng2 e;

    public bg2(ng2 ng2Var, hzb hzbVar, float f, boolean z) {
        this.e = ng2Var;
        this.b = hzbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ng2 ng2Var = this.e;
        ng2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && ng2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
