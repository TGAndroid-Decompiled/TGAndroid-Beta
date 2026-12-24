package defpackage;

import android.animation.ValueAnimator;
public final class v72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q82 b;

    public v72(q82 q82Var, byte b) {
        this.a = b;
        this.b = q82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q82 q82Var = this.b;
        switch (b) {
            case 0:
                q82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                q82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
