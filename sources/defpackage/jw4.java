package defpackage;

import android.animation.ValueAnimator;
public final class jw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final an0 b;

    public jw4(an0 an0Var, byte b) {
        this.a = b;
        this.b = an0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        an0 an0Var = this.b;
        switch (b) {
            case 0:
                ((tw4) an0Var.c).invalidate();
                return;
            default:
                ((tw4) an0Var.c).invalidate();
                return;
        }
    }
}
