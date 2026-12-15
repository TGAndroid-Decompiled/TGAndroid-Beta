package defpackage;

import android.animation.ValueAnimator;
public final class bk3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nm3 b;
    public final float c;

    public bk3(nm3 nm3Var, float f, byte b) {
        this.a = b;
        this.b = nm3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.g4(f, valueAnimator);
                return;
            default:
                nm3Var.U3(f, valueAnimator);
                return;
        }
    }
}
