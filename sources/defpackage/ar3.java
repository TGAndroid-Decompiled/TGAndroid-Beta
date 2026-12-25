package defpackage;

import android.animation.ValueAnimator;
public final class ar3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cr3 b;

    public ar3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                cr3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cr3Var.requestLayout();
                my2 my2Var = cr3Var.c;
                if (my2Var != null) {
                    my2Var.accept(Float.valueOf(cr3Var.a));
                    return;
                }
                return;
            default:
                cr3Var.getClass();
                cr3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cr3Var.requestLayout();
                my2 my2Var2 = cr3Var.c;
                if (my2Var2 != null) {
                    my2Var2.accept(Float.valueOf(cr3Var.a));
                    return;
                }
                return;
        }
    }
}
