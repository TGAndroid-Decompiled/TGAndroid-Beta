package defpackage;

import android.animation.ValueAnimator;
public final class ux9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ly9 b;

    public ux9(ly9 ly9Var, byte b) {
        this.a = b;
        this.b = ly9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                ly9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly9Var.I0();
                ly9Var.T.setTranslationX(cn.Y1(ly9Var.M, ly9Var.K[0] - ly9Var.L[0], 0));
                ly9Var.T.setTranslationY(cn.Y1(ly9Var.M, ly9Var.K[1] - ly9Var.L[1], 0));
                ly9Var.S.invalidate();
                return;
            default:
                ly9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly9Var.j0();
                return;
        }
    }
}
