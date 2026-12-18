package defpackage;

import android.animation.ValueAnimator;
public final class pm3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bp3 b;
    public final float c;

    public pm3(bp3 bp3Var, float f, byte b) {
        this.a = b;
        this.b = bp3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.n4(f, valueAnimator);
                return;
            default:
                bp3Var.b4(f, valueAnimator);
                return;
        }
    }
}
