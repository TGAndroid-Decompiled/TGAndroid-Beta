package defpackage;

import android.animation.ValueAnimator;
public final class sn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eq3 b;
    public final float c;

    public sn3(eq3 eq3Var, float f, byte b) {
        this.a = b;
        this.b = eq3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.n4(f, valueAnimator);
                return;
            default:
                eq3Var.b4(f, valueAnimator);
                return;
        }
    }
}
