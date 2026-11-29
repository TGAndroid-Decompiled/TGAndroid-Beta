package defpackage;

import android.animation.ValueAnimator;
public final class bh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ih4 b;

    public bh4(ih4 ih4Var, byte b) {
        this.a = b;
        this.b = ih4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ih4 ih4Var = this.b;
        switch (b) {
            case 0:
                ih4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var.invalidate();
                return;
            default:
                ih4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var.invalidate();
                return;
        }
    }
}
