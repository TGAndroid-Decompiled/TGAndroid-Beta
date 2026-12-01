package defpackage;

import android.animation.ValueAnimator;
public final class od5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sd5 b;

    public od5(sd5 sd5Var, byte b) {
        this.a = b;
        this.b = sd5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sd5 sd5Var = this.b;
        switch (b) {
            case 0:
                sd5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd5Var.i();
                qd5 qd5Var = sd5Var.a;
                if (qd5Var.getParent() != null) {
                    sd5Var.n.updateViewLayout(qd5Var, sd5Var.s);
                    return;
                }
                return;
            default:
                sd5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd5 qd5Var2 = sd5Var.a;
                if (qd5Var2.getParent() != null) {
                    sd5Var.n.updateViewLayout(qd5Var2, sd5Var.s);
                    return;
                }
                return;
        }
    }
}
