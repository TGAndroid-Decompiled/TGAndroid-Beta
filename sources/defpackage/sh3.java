package defpackage;

import android.animation.ValueAnimator;
public final class sh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gk3 b;
    public final float c;

    public sh3(gk3 gk3Var, float f, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.e4(f, valueAnimator);
                return;
            default:
                gk3Var.S3(f, valueAnimator);
                return;
        }
    }
}
