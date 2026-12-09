package defpackage;

import android.animation.ValueAnimator;
public final class fpa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eqa b;
    public final kra c;

    public fpa(kra kraVar, eqa eqaVar, byte b) {
        this.a = b;
        this.c = kraVar;
        this.b = eqaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eqa eqaVar = this.b;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                kraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqaVar.h.invalidate();
                return;
            default:
                kraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqaVar.h.invalidate();
                return;
        }
    }
}
