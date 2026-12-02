package defpackage;

import android.animation.ValueAnimator;
public final class ej3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl3 b;
    public final float c;

    public ej3(rl3 rl3Var, float f, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.f4(f, valueAnimator);
                return;
            default:
                rl3Var.T3(f, valueAnimator);
                return;
        }
    }
}
