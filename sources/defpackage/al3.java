package defpackage;

import android.animation.ValueAnimator;
public final class al3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cl3 b;

    public al3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                cl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cl3Var.requestLayout();
                yt2 yt2Var = cl3Var.c;
                if (yt2Var != null) {
                    yt2Var.accept(Float.valueOf(cl3Var.a));
                    return;
                }
                return;
            default:
                cl3Var.getClass();
                cl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cl3Var.requestLayout();
                yt2 yt2Var2 = cl3Var.c;
                if (yt2Var2 != null) {
                    yt2Var2.accept(Float.valueOf(cl3Var.a));
                    return;
                }
                return;
        }
    }
}
