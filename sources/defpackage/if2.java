package defpackage;

import android.animation.ValueAnimator;
public final class if2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final wtb b;
    public final float c;
    public final boolean d;
    public final uf2 e;

    public if2(uf2 uf2Var, wtb wtbVar, float f, boolean z) {
        this.e = uf2Var;
        this.b = wtbVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        uf2 uf2Var = this.e;
        uf2Var.L1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && uf2Var.L1 > 0.5f) {
            this.a = true;
        }
    }
}
