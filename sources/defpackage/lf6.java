package defpackage;

import android.animation.ValueAnimator;
public final class lf6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final of6 b;
    public final nf6 c;

    public lf6(of6 of6Var, nf6 nf6Var, byte b) {
        this.a = b;
        this.b = of6Var;
        this.c = nf6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nf6 nf6Var = this.c;
        of6 of6Var = this.b;
        switch (b) {
            case 0:
                nf6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of6Var.invalidate();
                return;
            default:
                of6Var.getClass();
                nf6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of6Var.invalidate();
                return;
        }
    }
}
