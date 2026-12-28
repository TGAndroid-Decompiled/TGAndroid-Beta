package defpackage;

import android.animation.ValueAnimator;
public final class qa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ra b;
    public final j73 c;

    public qa(ra raVar, j73 j73Var, byte b) {
        this.a = b;
        this.b = raVar;
        this.c = j73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j73 j73Var = this.c;
        ra raVar = this.b;
        switch (b) {
            case 0:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                j73Var.invalidate();
                return;
            default:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                j73Var.invalidate();
                return;
        }
    }
}
