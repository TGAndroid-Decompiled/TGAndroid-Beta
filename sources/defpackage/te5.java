package defpackage;

import android.animation.ValueAnimator;
public final class te5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final we5 b;

    public te5(we5 we5Var, byte b) {
        this.a = b;
        this.b = we5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        we5 we5Var = this.b;
        switch (b) {
            case 0:
                we5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                we5Var.i();
                ue5 ue5Var = we5Var.a;
                if (ue5Var.getParent() != null) {
                    we5Var.n.updateViewLayout(ue5Var, we5Var.s);
                    return;
                }
                return;
            default:
                we5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue5 ue5Var2 = we5Var.a;
                if (ue5Var2.getParent() != null) {
                    we5Var.n.updateViewLayout(ue5Var2, we5Var.s);
                    return;
                }
                return;
        }
    }
}
