package defpackage;

import android.animation.ValueAnimator;
public final class qe5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ue5 b;

    public qe5(ue5 ue5Var, byte b) {
        this.a = b;
        this.b = ue5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ue5 ue5Var = this.b;
        switch (b) {
            case 0:
                ue5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue5Var.i();
                se5 se5Var = ue5Var.a;
                if (se5Var.getParent() != null) {
                    ue5Var.n.updateViewLayout(se5Var, ue5Var.s);
                    return;
                }
                return;
            default:
                ue5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                se5 se5Var2 = ue5Var.a;
                if (se5Var2.getParent() != null) {
                    ue5Var.n.updateViewLayout(se5Var2, ue5Var.s);
                    return;
                }
                return;
        }
    }
}
