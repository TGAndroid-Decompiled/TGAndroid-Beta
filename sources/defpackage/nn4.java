package defpackage;

import android.animation.ValueAnimator;
public final class nn4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final un4 b;

    public nn4(un4 un4Var, byte b) {
        this.a = b;
        this.b = un4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        un4 un4Var = this.b;
        switch (b) {
            case 0:
                un4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un4Var.invalidate();
                return;
            default:
                un4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un4Var.invalidate();
                return;
        }
    }
}
