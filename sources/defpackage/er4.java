package defpackage;

import android.animation.ValueAnimator;
public final class er4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gr4 b;

    public er4(gr4 gr4Var, byte b) {
        this.a = b;
        this.b = gr4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gr4 gr4Var = this.b;
        switch (b) {
            case 0:
                gr4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr4Var.invalidate();
                return;
            case 1:
                gr4Var.getClass();
                gr4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                gr4Var.invalidate();
                return;
            default:
                gr4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr4Var.invalidate();
                return;
        }
    }
}
