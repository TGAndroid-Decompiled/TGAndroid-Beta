package defpackage;

import android.animation.ValueAnimator;
public final class mh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qh5 b;

    public mh5(qh5 qh5Var, byte b) {
        this.a = b;
        this.b = qh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qh5 qh5Var = this.b;
        switch (b) {
            case 0:
                qh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qh5Var.i();
                oh5 oh5Var = qh5Var.a;
                if (oh5Var.getParent() != null) {
                    qh5Var.n.updateViewLayout(oh5Var, qh5Var.s);
                    return;
                }
                return;
            default:
                qh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oh5 oh5Var2 = qh5Var.a;
                if (oh5Var2.getParent() != null) {
                    qh5Var.n.updateViewLayout(oh5Var2, qh5Var.s);
                    return;
                }
                return;
        }
    }
}
