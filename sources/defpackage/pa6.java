package defpackage;

import android.animation.ValueAnimator;
public final class pa6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sa6 b;
    public final ra6 c;

    public pa6(sa6 sa6Var, ra6 ra6Var, byte b) {
        this.a = b;
        this.b = sa6Var;
        this.c = ra6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ra6 ra6Var = this.c;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sa6Var.invalidate();
                return;
            default:
                sa6Var.getClass();
                ra6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sa6Var.invalidate();
                return;
        }
    }
}
