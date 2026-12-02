package defpackage;

import android.animation.ValueAnimator;
public final class iw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zm0 b;

    public iw4(zm0 zm0Var, byte b) {
        this.a = b;
        this.b = zm0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm0 zm0Var = this.b;
        switch (b) {
            case 0:
                ((sw4) zm0Var.c).invalidate();
                return;
            default:
                ((sw4) zm0Var.c).invalidate();
                return;
        }
    }
}
