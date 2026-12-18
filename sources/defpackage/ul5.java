package defpackage;

import android.animation.ValueAnimator;
public final class ul5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yl5 b;

    public ul5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl5Var.i();
                wl5 wl5Var = yl5Var.a;
                if (wl5Var.getParent() != null) {
                    yl5Var.n.updateViewLayout(wl5Var, yl5Var.s);
                    return;
                }
                return;
            default:
                yl5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl5 wl5Var2 = yl5Var.a;
                if (wl5Var2.getParent() != null) {
                    yl5Var.n.updateViewLayout(wl5Var2, yl5Var.s);
                    return;
                }
                return;
        }
    }
}
