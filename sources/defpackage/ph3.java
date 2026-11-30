package defpackage;

import android.animation.ValueAnimator;
public final class ph3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dk3 b;
    public final float c;

    public ph3(dk3 dk3Var, float f, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.e4(f, valueAnimator);
                return;
            default:
                dk3Var.S3(f, valueAnimator);
                return;
        }
    }
}
