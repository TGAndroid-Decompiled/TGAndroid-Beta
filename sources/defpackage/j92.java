package defpackage;

import android.animation.ValueAnimator;
public final class j92 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n92 b;

    public j92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                n92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n92Var.invalidate();
                return;
            default:
                n92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n92Var.invalidate();
                return;
        }
    }
}
