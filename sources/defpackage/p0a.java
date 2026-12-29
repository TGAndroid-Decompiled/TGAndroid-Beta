package defpackage;

import android.animation.ValueAnimator;
public final class p0a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d1a b;

    public p0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                d1aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gva gvaVar = d1aVar.I;
                if (gvaVar.getTitleTextView() != null) {
                    gvaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
            case 2:
                d1aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                d1aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1aVar.f.requestLayout();
                return;
        }
    }
}
