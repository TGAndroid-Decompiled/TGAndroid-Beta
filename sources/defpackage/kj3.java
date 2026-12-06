package defpackage;

import android.animation.ValueAnimator;
public final class kj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xl3 b;
    public final float c;

    public kj3(xl3 xl3Var, float f, byte b) {
        this.a = b;
        this.b = xl3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.f4(f, valueAnimator);
                return;
            default:
                xl3Var.T3(f, valueAnimator);
                return;
        }
    }
}
