package defpackage;

import android.animation.ValueAnimator;
public final class fj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sl3 b;
    public final float c;

    public fj3(sl3 sl3Var, float f, byte b) {
        this.a = b;
        this.b = sl3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.f4(f, valueAnimator);
                return;
            default:
                sl3Var.T3(f, valueAnimator);
                return;
        }
    }
}
