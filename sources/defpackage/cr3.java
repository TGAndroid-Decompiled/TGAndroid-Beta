package defpackage;

import android.animation.ValueAnimator;
public final class cr3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final er3 b;

    public cr3(er3 er3Var, byte b) {
        this.a = b;
        this.b = er3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        er3 er3Var = this.b;
        switch (b) {
            case 0:
                er3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                er3Var.requestLayout();
                oy2 oy2Var = er3Var.c;
                if (oy2Var != null) {
                    oy2Var.accept(Float.valueOf(er3Var.a));
                    return;
                }
                return;
            default:
                er3Var.getClass();
                er3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                er3Var.requestLayout();
                oy2 oy2Var2 = er3Var.c;
                if (oy2Var2 != null) {
                    oy2Var2.accept(Float.valueOf(er3Var.a));
                    return;
                }
                return;
        }
    }
}
