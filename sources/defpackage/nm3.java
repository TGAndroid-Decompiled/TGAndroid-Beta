package defpackage;

import android.animation.ValueAnimator;
public final class nm3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pm3 b;

    public nm3(pm3 pm3Var, byte b) {
        this.a = b;
        this.b = pm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pm3 pm3Var = this.b;
        switch (b) {
            case 0:
                pm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm3Var.requestLayout();
                lv2 lv2Var = pm3Var.c;
                if (lv2Var != null) {
                    lv2Var.accept(Float.valueOf(pm3Var.a));
                    return;
                }
                return;
            default:
                pm3Var.getClass();
                pm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm3Var.requestLayout();
                lv2 lv2Var2 = pm3Var.c;
                if (lv2Var2 != null) {
                    lv2Var2.accept(Float.valueOf(pm3Var.a));
                    return;
                }
                return;
        }
    }
}
