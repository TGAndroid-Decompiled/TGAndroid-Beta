package defpackage;

import android.animation.ValueAnimator;
public final class oi3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bl3 b;
    public final float c;

    public oi3(bl3 bl3Var, float f, byte b) {
        this.a = b;
        this.b = bl3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.f4(f, valueAnimator);
                return;
            default:
                bl3Var.T3(f, valueAnimator);
                return;
        }
    }
}
