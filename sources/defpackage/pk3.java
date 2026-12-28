package defpackage;

import android.animation.ValueAnimator;
public final class pk3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zm3 b;
    public final float c;

    public pk3(zm3 zm3Var, float f, byte b) {
        this.a = b;
        this.b = zm3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.n4(f, valueAnimator);
                return;
            default:
                zm3Var.b4(f, valueAnimator);
                return;
        }
    }
}
