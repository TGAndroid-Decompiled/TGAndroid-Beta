package defpackage;

import android.animation.ValueAnimator;
public final class mm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zv1 b;
    public final dm1 c;

    public mm1(zv1 zv1Var, dm1 dm1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = dm1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dm1 dm1Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Y9 = hm.L(30.0f) * floatValue;
                zv1Var.O7();
                dm1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Y9 = hm.L(30.0f) * floatValue2;
                zv1Var.O7();
                zv1Var.Q7();
                dm1Var.setAlpha(floatValue2);
                return;
        }
    }
}
