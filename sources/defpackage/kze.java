package defpackage;

import android.animation.ValueAnimator;
public final class kze implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mze b;

    public kze(mze mzeVar, byte b) {
        this.a = b;
        this.b = mzeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mze mzeVar = this.b;
        switch (b) {
            case 0:
                zc zcVar = mzeVar.f;
                zcVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.invalidate();
                return;
            default:
                mzeVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzeVar.h();
                return;
        }
    }
}
