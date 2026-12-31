package defpackage;

import android.animation.ValueAnimator;
public final class lk9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zk9 b;

    public lk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk9Var.I0();
                zk9Var.T.setTranslationX(pm.Y1(zk9Var.M, zk9Var.K[0] - zk9Var.L[0], 0));
                zk9Var.T.setTranslationY(pm.Y1(zk9Var.M, zk9Var.K[1] - zk9Var.L[1], 0));
                zk9Var.S.invalidate();
                return;
            default:
                zk9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk9Var.j0();
                return;
        }
    }
}
