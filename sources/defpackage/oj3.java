package defpackage;

import android.animation.ValueAnimator;
public final class oj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final am3 b;
    public final float c;

    public oj3(am3 am3Var, float f, byte b) {
        this.a = b;
        this.b = am3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.g4(f, valueAnimator);
                return;
            default:
                am3Var.U3(f, valueAnimator);
                return;
        }
    }
}
