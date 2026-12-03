package defpackage;

import android.animation.ValueAnimator;
public final class lsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final msc b;

    public lsc(msc mscVar, byte b) {
        this.a = b;
        this.b = mscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                mscVar.getClass();
                mscVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.a(mscVar.S, mscVar.T);
                return;
            default:
                mscVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.invalidate();
                return;
        }
    }
}
