package defpackage;

import android.animation.ValueAnimator;
public final class je5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ne5 b;

    public je5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.i();
                le5 le5Var = ne5Var.a;
                if (le5Var.getParent() != null) {
                    ne5Var.n.updateViewLayout(le5Var, ne5Var.s);
                    return;
                }
                return;
            default:
                ne5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le5 le5Var2 = ne5Var.a;
                if (le5Var2.getParent() != null) {
                    ne5Var.n.updateViewLayout(le5Var2, ne5Var.s);
                    return;
                }
                return;
        }
    }
}
