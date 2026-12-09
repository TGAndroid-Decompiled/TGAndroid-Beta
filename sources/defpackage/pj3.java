package defpackage;

import android.animation.ValueAnimator;
public final class pj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bm3 b;
    public final float c;

    public pj3(bm3 bm3Var, float f, byte b) {
        this.a = b;
        this.b = bm3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.f4(f, valueAnimator);
                return;
            default:
                bm3Var.T3(f, valueAnimator);
                return;
        }
    }
}
