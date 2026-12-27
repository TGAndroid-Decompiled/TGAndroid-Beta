package defpackage;

import android.animation.ValueAnimator;
public final class sm5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wm5 b;

    public sm5(wm5 wm5Var, byte b) {
        this.a = b;
        this.b = wm5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wm5 wm5Var = this.b;
        switch (b) {
            case 0:
                wm5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wm5Var.i();
                um5 um5Var = wm5Var.a;
                if (um5Var.getParent() != null) {
                    wm5Var.n.updateViewLayout(um5Var, wm5Var.s);
                    return;
                }
                return;
            default:
                wm5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um5 um5Var2 = wm5Var.a;
                if (um5Var2.getParent() != null) {
                    wm5Var.n.updateViewLayout(um5Var2, wm5Var.s);
                    return;
                }
                return;
        }
    }
}
