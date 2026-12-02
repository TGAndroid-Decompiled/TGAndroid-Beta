package defpackage;

import android.animation.ValueAnimator;
public final class ie5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final me5 b;

    public ie5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.i();
                ke5 ke5Var = me5Var.a;
                if (ke5Var.getParent() != null) {
                    me5Var.n.updateViewLayout(ke5Var, me5Var.s);
                    return;
                }
                return;
            default:
                me5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ke5 ke5Var2 = me5Var.a;
                if (ke5Var2.getParent() != null) {
                    me5Var.n.updateViewLayout(ke5Var2, me5Var.s);
                    return;
                }
                return;
        }
    }
}
