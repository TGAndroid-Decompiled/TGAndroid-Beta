package defpackage;

import android.animation.ValueAnimator;
public final class sg6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vg6 b;
    public final ug6 c;

    public sg6(vg6 vg6Var, ug6 ug6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
        this.c = ug6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ug6 ug6Var = this.c;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg6Var.invalidate();
                return;
            default:
                vg6Var.getClass();
                ug6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg6Var.invalidate();
                return;
        }
    }
}
