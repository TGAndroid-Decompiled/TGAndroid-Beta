package defpackage;

import android.animation.ValueAnimator;
public final class q92 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u92 b;

    public q92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u92Var.invalidate();
                return;
            default:
                u92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u92Var.invalidate();
                return;
        }
    }
}
