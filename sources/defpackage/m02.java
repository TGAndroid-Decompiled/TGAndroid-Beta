package defpackage;

import android.animation.ValueAnimator;
public final class m02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j22 b;

    public m02(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.M1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                j22Var.H();
                j22Var.b.invalidate();
                return;
            case 2:
                j22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j22Var.G(j22Var.o3.a);
                return;
            case 3:
                j22Var.w1();
                return;
            default:
                j22Var.w1();
                return;
        }
    }
}
