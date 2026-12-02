package defpackage;

import android.animation.ValueAnimator;
public final class nm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bw1 b;
    public final em1 c;

    public nm1(bw1 bw1Var, em1 em1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = em1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        em1 em1Var = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Z9 = ol.M(30.0f) * floatValue;
                bw1Var.N7();
                em1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Z9 = ol.M(30.0f) * floatValue2;
                bw1Var.N7();
                bw1Var.P7();
                em1Var.setAlpha(floatValue2);
                return;
        }
    }
}
