package defpackage;

import android.animation.ValueAnimator;
public final class ov4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nm0 b;

    public ov4(nm0 nm0Var, byte b) {
        this.a = b;
        this.b = nm0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nm0 nm0Var = this.b;
        switch (b) {
            case 0:
                ((yv4) nm0Var.c).invalidate();
                return;
            default:
                ((yv4) nm0Var.c).invalidate();
                return;
        }
    }
}
