package defpackage;

import android.animation.ValueAnimator;
public final class ck3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final om3 b;
    public final float c;

    public ck3(om3 om3Var, float f, byte b) {
        this.a = b;
        this.b = om3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.g4(f, valueAnimator);
                return;
            default:
                om3Var.U3(f, valueAnimator);
                return;
        }
    }
}
