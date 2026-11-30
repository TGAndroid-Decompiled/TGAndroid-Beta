package defpackage;

import android.animation.ValueAnimator;
public final class pc5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tc5 b;

    public pc5(tc5 tc5Var, byte b) {
        this.a = b;
        this.b = tc5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tc5 tc5Var = this.b;
        switch (b) {
            case 0:
                tc5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc5Var.i();
                rc5 rc5Var = tc5Var.a;
                if (rc5Var.getParent() != null) {
                    tc5Var.n.updateViewLayout(rc5Var, tc5Var.s);
                    return;
                }
                return;
            default:
                tc5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rc5 rc5Var2 = tc5Var.a;
                if (rc5Var2.getParent() != null) {
                    tc5Var.n.updateViewLayout(rc5Var2, tc5Var.s);
                    return;
                }
                return;
        }
    }
}
