package defpackage;

import android.animation.ValueAnimator;
public final class em3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gm3 b;

    public em3(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                gm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm3Var.requestLayout();
                au2 au2Var = gm3Var.c;
                if (au2Var != null) {
                    au2Var.accept(Float.valueOf(gm3Var.a));
                    return;
                }
                return;
            default:
                gm3Var.getClass();
                gm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm3Var.requestLayout();
                au2 au2Var2 = gm3Var.c;
                if (au2Var2 != null) {
                    au2Var2.accept(Float.valueOf(gm3Var.a));
                    return;
                }
                return;
        }
    }
}
