package defpackage;

import android.animation.ValueAnimator;
public final class ul3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wl3 b;

    public ul3(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                wl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl3Var.requestLayout();
                su2 su2Var = wl3Var.c;
                if (su2Var != null) {
                    su2Var.accept(Float.valueOf(wl3Var.a));
                    return;
                }
                return;
            default:
                wl3Var.getClass();
                wl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl3Var.requestLayout();
                su2 su2Var2 = wl3Var.c;
                if (su2Var2 != null) {
                    su2Var2.accept(Float.valueOf(wl3Var.a));
                    return;
                }
                return;
        }
    }
}
