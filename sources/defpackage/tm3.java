package defpackage;

import android.animation.ValueAnimator;
public final class tm3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vm3 b;

    public tm3(vm3 vm3Var, byte b) {
        this.a = b;
        this.b = vm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vm3 vm3Var = this.b;
        switch (b) {
            case 0:
                vm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm3Var.requestLayout();
                pv2 pv2Var = vm3Var.c;
                if (pv2Var != null) {
                    pv2Var.accept(Float.valueOf(vm3Var.a));
                    return;
                }
                return;
            default:
                vm3Var.getClass();
                vm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm3Var.requestLayout();
                pv2 pv2Var2 = vm3Var.c;
                if (pv2Var2 != null) {
                    pv2Var2.accept(Float.valueOf(vm3Var.a));
                    return;
                }
                return;
        }
    }
}
