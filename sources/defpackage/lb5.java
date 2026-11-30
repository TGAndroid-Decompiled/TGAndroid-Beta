package defpackage;

import android.animation.ValueAnimator;
public final class lb5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pb5 b;

    public lb5(pb5 pb5Var, byte b) {
        this.a = b;
        this.b = pb5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pb5 pb5Var = this.b;
        switch (b) {
            case 0:
                pb5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pb5Var.i();
                nb5 nb5Var = pb5Var.a;
                if (nb5Var.getParent() != null) {
                    pb5Var.n.updateViewLayout(nb5Var, pb5Var.s);
                    return;
                }
                return;
            default:
                pb5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb5 nb5Var2 = pb5Var.a;
                if (nb5Var2.getParent() != null) {
                    pb5Var.n.updateViewLayout(nb5Var2, pb5Var.s);
                    return;
                }
                return;
        }
    }
}
