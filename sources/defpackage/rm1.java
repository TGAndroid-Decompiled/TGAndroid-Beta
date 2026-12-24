package defpackage;

import android.animation.ValueAnimator;
public final class rm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zv1 b;
    public final im1 c;

    public rm1(zv1 zv1Var, im1 im1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = im1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        im1 im1Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.ea = bm.M(30.0f) * floatValue;
                zv1Var.L7();
                im1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.ea = bm.M(30.0f) * floatValue2;
                zv1Var.L7();
                zv1Var.N7();
                im1Var.setAlpha(floatValue2);
                return;
        }
    }
}
