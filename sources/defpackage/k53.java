package defpackage;

import android.animation.ValueAnimator;
public final class k53 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p53 b;

    public k53(p53 p53Var, byte b) {
        this.a = b;
        this.b = p53Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                p53Var.getClass();
                p53Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                p53Var.a.invalidate();
                return;
        }
    }
}
