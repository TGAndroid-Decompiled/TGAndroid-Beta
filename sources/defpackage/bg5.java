package defpackage;

import android.animation.ValueAnimator;
public final class bg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fg5 b;

    public bg5(fg5 fg5Var, byte b) {
        this.a = b;
        this.b = fg5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fg5 fg5Var = this.b;
        switch (b) {
            case 0:
                fg5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg5Var.i();
                dg5 dg5Var = fg5Var.a;
                if (dg5Var.getParent() != null) {
                    fg5Var.n.updateViewLayout(dg5Var, fg5Var.s);
                    return;
                }
                return;
            default:
                fg5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg5 dg5Var2 = fg5Var.a;
                if (dg5Var2.getParent() != null) {
                    fg5Var.n.updateViewLayout(dg5Var2, fg5Var.s);
                    return;
                }
                return;
        }
    }
}
