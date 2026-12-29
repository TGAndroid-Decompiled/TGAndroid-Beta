package defpackage;

import android.animation.ValueAnimator;
public final class ty4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final co0 b;

    public ty4(co0 co0Var, byte b) {
        this.a = b;
        this.b = co0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        co0 co0Var = this.b;
        switch (b) {
            case 0:
                ((dz4) co0Var.c).invalidate();
                return;
            default:
                ((dz4) co0Var.c).invalidate();
                return;
        }
    }
}
