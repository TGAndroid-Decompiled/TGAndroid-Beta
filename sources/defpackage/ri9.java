package defpackage;

import android.animation.ValueAnimator;
public final class ri9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gj9 b;

    public ri9(gj9 gj9Var, byte b) {
        this.a = b;
        this.b = gj9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                gj9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj9Var.z0();
                gj9Var.Q.setTranslationX(gl.V1(gj9Var.J, gj9Var.H[0] - gj9Var.I[0], 0));
                gj9Var.Q.setTranslationY(gl.V1(gj9Var.J, gj9Var.H[1] - gj9Var.I[1], 0));
                gj9Var.P.invalidate();
                return;
            default:
                gj9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj9Var.a0();
                return;
        }
    }
}
