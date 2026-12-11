package defpackage;

import android.animation.ValueAnimator;
public final class f12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b32 b;

    public f12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.M1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                b32Var.G();
                b32Var.b.invalidate();
                return;
            case 2:
                b32Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b32Var.F(b32Var.o3.a);
                return;
            case 3:
                b32Var.w1();
                return;
            default:
                b32Var.w1();
                return;
        }
    }
}
