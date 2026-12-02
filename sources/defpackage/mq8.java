package defpackage;

import android.animation.ValueAnimator;
public final class mq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qq8 b;

    public mq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq8Var.E2.getLayoutParams().height = ol.V1(floatValue, qq8Var.F2[0].getHeight(), qq8Var.F2[1].getHeight());
                qq8Var.E2.requestLayout();
                return;
            default:
                qq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq8Var.c.invalidate();
                return;
        }
    }
}
