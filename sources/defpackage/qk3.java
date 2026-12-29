package defpackage;

import android.animation.ValueAnimator;
public final class qk3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final an3 b;
    public final float c;

    public qk3(an3 an3Var, float f, byte b) {
        this.a = b;
        this.b = an3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.n4(f, valueAnimator);
                return;
            default:
                an3Var.b4(f, valueAnimator);
                return;
        }
    }
}
