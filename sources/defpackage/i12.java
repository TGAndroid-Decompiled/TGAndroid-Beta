package defpackage;

import android.animation.ValueAnimator;
public final class i12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f32 b;

    public i12(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.M1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                f32Var.H();
                f32Var.b.invalidate();
                return;
            case 2:
                f32Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f32Var.G(f32Var.o3.a);
                return;
            case 3:
                f32Var.w1();
                return;
            default:
                f32Var.w1();
                return;
        }
    }
}
