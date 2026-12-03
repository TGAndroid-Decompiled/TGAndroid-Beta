package defpackage;

import android.animation.ValueAnimator;
public final class rd3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zd3 b;

    public rd3(zd3 zd3Var, pd9 pd9Var, byte b) {
        this.a = b;
        this.b = zd3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.Q();
                return;
            default:
                zd3Var.M();
                return;
        }
    }
}
