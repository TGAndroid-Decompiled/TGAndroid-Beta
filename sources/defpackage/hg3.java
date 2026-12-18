package defpackage;

import android.animation.ValueAnimator;
public final class hg3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pg3 b;

    public hg3(pg3 pg3Var, co9 co9Var, byte b) {
        this.a = b;
        this.b = pg3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pg3 pg3Var = this.b;
        switch (b) {
            case 0:
                pg3Var.Q();
                return;
            default:
                pg3Var.M();
                return;
        }
    }
}
