package defpackage;

import android.animation.ValueAnimator;
public final class un3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gq3 b;
    public final float c;

    public un3(gq3 gq3Var, float f, byte b) {
        this.a = b;
        this.b = gq3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.n4(f, valueAnimator);
                return;
            default:
                gq3Var.b4(f, valueAnimator);
                return;
        }
    }
}
