package defpackage;

import android.animation.ValueAnimator;
public final class dw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wn0 b;

    public dw4(wn0 wn0Var, byte b) {
        this.a = b;
        this.b = wn0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn0 wn0Var = this.b;
        switch (b) {
            case 0:
                ((nw4) wn0Var.c).invalidate();
                return;
            default:
                ((nw4) wn0Var.c).invalidate();
                return;
        }
    }
}
