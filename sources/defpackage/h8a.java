package defpackage;

import android.animation.ValueAnimator;
public final class h8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y8a b;

    public h8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                y8aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                y8aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8aVar.f.requestLayout();
                return;
            default:
                y8aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n4b n4bVar = y8aVar.I;
                if (n4bVar.getTitleTextView() != null) {
                    n4bVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
