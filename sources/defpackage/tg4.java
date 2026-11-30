package defpackage;

import android.animation.ValueAnimator;
public final class tg4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ah4 b;

    public tg4(ah4 ah4Var, byte b) {
        this.a = b;
        this.b = ah4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ah4 ah4Var = this.b;
        switch (b) {
            case 0:
                ah4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah4Var.invalidate();
                return;
            default:
                ah4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah4Var.invalidate();
                return;
        }
    }
}
