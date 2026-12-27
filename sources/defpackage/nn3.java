package defpackage;

import android.animation.ValueAnimator;
public final class nn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zp3 b;
    public final float c;

    public nn3(zp3 zp3Var, float f, byte b) {
        this.a = b;
        this.b = zp3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.n4(f, valueAnimator);
                return;
            default:
                zp3Var.b4(f, valueAnimator);
                return;
        }
    }
}
