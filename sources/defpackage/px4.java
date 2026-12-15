package defpackage;

import android.animation.ValueAnimator;
public final class px4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ln0 b;

    public px4(ln0 ln0Var, byte b) {
        this.a = b;
        this.b = ln0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln0 ln0Var = this.b;
        switch (b) {
            case 0:
                ((by4) ln0Var.c).invalidate();
                return;
            default:
                ((by4) ln0Var.c).invalidate();
                return;
        }
    }
}
