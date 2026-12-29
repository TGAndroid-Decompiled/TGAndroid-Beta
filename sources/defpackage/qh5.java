package defpackage;

import android.animation.ValueAnimator;
public final class qh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final th5 b;

    public qh5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                th5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th5Var.i();
                rh5 rh5Var = th5Var.a;
                if (rh5Var.getParent() != null) {
                    th5Var.n.updateViewLayout(rh5Var, th5Var.s);
                    return;
                }
                return;
            default:
                th5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh5 rh5Var2 = th5Var.a;
                if (rh5Var2.getParent() != null) {
                    th5Var.n.updateViewLayout(rh5Var2, th5Var.s);
                    return;
                }
                return;
        }
    }
}
