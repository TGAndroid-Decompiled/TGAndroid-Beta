package defpackage;

import android.animation.ValueAnimator;
public final class o92 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s92 b;

    public o92(s92 s92Var, byte b) {
        this.a = b;
        this.b = s92Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s92 s92Var = this.b;
        switch (b) {
            case 0:
                s92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s92Var.invalidate();
                return;
            default:
                s92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s92Var.invalidate();
                return;
        }
    }
}
