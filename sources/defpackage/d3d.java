package defpackage;

import android.animation.ValueAnimator;
public final class d3d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s4d b;

    public d3d(s4d s4dVar, byte b) {
        this.a = b;
        this.b = s4dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s4d s4dVar = this.b;
        switch (b) {
            case 0:
                s4dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                s4dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s4dVar.c1();
                return;
        }
    }
}
