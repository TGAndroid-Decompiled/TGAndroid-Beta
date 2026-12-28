package defpackage;

import android.animation.ValueAnimator;
public final class kwe implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mwe b;

    public kwe(mwe mweVar, byte b) {
        this.a = b;
        this.b = mweVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mwe mweVar = this.b;
        switch (b) {
            case 0:
                mweVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mweVar.h();
                mweVar.g();
                return;
            default:
                mweVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mweVar.h.invalidate();
                return;
        }
    }
}
