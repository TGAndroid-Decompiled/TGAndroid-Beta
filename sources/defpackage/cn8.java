package defpackage;

import android.animation.ValueAnimator;
public final class cn8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final en8 b;

    public cn8(en8 en8Var, byte b) {
        this.a = b;
        this.b = en8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                en8Var.getClass();
                en8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en8Var.invalidate();
                return;
            default:
                en8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en8Var.invalidate();
                return;
        }
    }
}
