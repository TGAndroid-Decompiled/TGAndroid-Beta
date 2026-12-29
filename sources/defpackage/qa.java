package defpackage;

import android.animation.ValueAnimator;
public final class qa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ra b;
    public final k73 c;

    public qa(ra raVar, k73 k73Var, byte b) {
        this.a = b;
        this.b = raVar;
        this.c = k73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k73 k73Var = this.c;
        ra raVar = this.b;
        switch (b) {
            case 0:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k73Var.invalidate();
                return;
            default:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k73Var.invalidate();
                return;
        }
    }
}
