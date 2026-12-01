package defpackage;

import android.animation.ValueAnimator;
public final class li3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yk3 b;
    public final float c;

    public li3(yk3 yk3Var, float f, byte b) {
        this.a = b;
        this.b = yk3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.e4(f, valueAnimator);
                return;
            default:
                yk3Var.S3(f, valueAnimator);
                return;
        }
    }
}
