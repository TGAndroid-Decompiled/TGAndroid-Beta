package defpackage;

import android.animation.ValueAnimator;
public final class g96 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j96 b;
    public final i96 c;

    public g96(j96 j96Var, i96 i96Var, byte b) {
        this.a = b;
        this.b = j96Var;
        this.c = i96Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i96 i96Var = this.c;
        j96 j96Var = this.b;
        switch (b) {
            case 0:
                i96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j96Var.invalidate();
                return;
            default:
                j96Var.getClass();
                i96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j96Var.invalidate();
                return;
        }
    }
}
