package defpackage;

import android.animation.ValueAnimator;
public final class cl3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final el3 b;

    public cl3(el3 el3Var, byte b) {
        this.a = b;
        this.b = el3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        el3 el3Var = this.b;
        switch (b) {
            case 0:
                el3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el3Var.requestLayout();
                yt2 yt2Var = el3Var.c;
                if (yt2Var != null) {
                    yt2Var.accept(Float.valueOf(el3Var.a));
                    return;
                }
                return;
            default:
                el3Var.getClass();
                el3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el3Var.requestLayout();
                yt2 yt2Var2 = el3Var.c;
                if (yt2Var2 != null) {
                    yt2Var2.accept(Float.valueOf(el3Var.a));
                    return;
                }
                return;
        }
    }
}
