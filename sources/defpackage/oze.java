package defpackage;

import android.animation.ValueAnimator;
public final class oze implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qze b;

    public oze(qze qzeVar, byte b) {
        this.a = b;
        this.b = qzeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qze qzeVar = this.b;
        switch (b) {
            case 0:
                qzeVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qzeVar.h();
                qzeVar.g();
                return;
            default:
                qzeVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                qzeVar.h.invalidate();
                return;
        }
    }
}
