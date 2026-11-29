package defpackage;

import android.animation.ValueAnimator;
public final class ic5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mc5 b;

    public ic5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                mc5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc5Var.i();
                kc5 kc5Var = mc5Var.a;
                if (kc5Var.getParent() != null) {
                    mc5Var.n.updateViewLayout(kc5Var, mc5Var.s);
                    return;
                }
                return;
            default:
                mc5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5 kc5Var2 = mc5Var.a;
                if (kc5Var2.getParent() != null) {
                    mc5Var.n.updateViewLayout(kc5Var2, mc5Var.s);
                    return;
                }
                return;
        }
    }
}
