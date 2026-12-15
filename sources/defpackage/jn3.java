package defpackage;

import android.animation.ValueAnimator;
public final class jn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ln3 b;

    public jn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                ln3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.requestLayout();
                fw2 fw2Var = ln3Var.c;
                if (fw2Var != null) {
                    fw2Var.accept(Float.valueOf(ln3Var.a));
                    return;
                }
                return;
            default:
                ln3Var.getClass();
                ln3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.requestLayout();
                fw2 fw2Var2 = ln3Var.c;
                if (fw2Var2 != null) {
                    fw2Var2.accept(Float.valueOf(ln3Var.a));
                    return;
                }
                return;
        }
    }
}
