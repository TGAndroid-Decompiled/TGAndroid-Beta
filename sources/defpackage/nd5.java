package defpackage;

import android.animation.ValueAnimator;
public final class nd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rd5 b;

    public nd5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rd5Var.i();
                pd5 pd5Var = rd5Var.a;
                if (pd5Var.getParent() != null) {
                    rd5Var.n.updateViewLayout(pd5Var, rd5Var.s);
                    return;
                }
                return;
            default:
                rd5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd5 pd5Var2 = rd5Var.a;
                if (pd5Var2.getParent() != null) {
                    rd5Var.n.updateViewLayout(pd5Var2, rd5Var.s);
                    return;
                }
                return;
        }
    }
}
