package defpackage;

import android.animation.ValueAnimator;
public final class sk4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zk4 b;

    public sk4(zk4 zk4Var, byte b) {
        this.a = b;
        this.b = zk4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zk4 zk4Var = this.b;
        switch (b) {
            case 0:
                zk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk4Var.invalidate();
                return;
            default:
                zk4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk4Var.invalidate();
                return;
        }
    }
}
