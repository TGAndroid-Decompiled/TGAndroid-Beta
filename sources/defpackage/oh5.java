package defpackage;

import android.animation.ValueAnimator;
public final class oh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rh5 b;

    public oh5(rh5 rh5Var, byte b) {
        this.a = b;
        this.b = rh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rh5 rh5Var = this.b;
        switch (b) {
            case 0:
                rh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh5Var.i();
                ph5 ph5Var = rh5Var.a;
                if (ph5Var.getParent() != null) {
                    rh5Var.n.updateViewLayout(ph5Var, rh5Var.s);
                    return;
                }
                return;
            default:
                rh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ph5 ph5Var2 = rh5Var.a;
                if (ph5Var2.getParent() != null) {
                    rh5Var.n.updateViewLayout(ph5Var2, rh5Var.s);
                    return;
                }
                return;
        }
    }
}
