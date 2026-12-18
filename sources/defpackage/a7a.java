package defpackage;

import android.animation.ValueAnimator;
public final class a7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r7a b;

    public a7a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                r7aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                r7aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r7aVar.f.requestLayout();
                return;
            default:
                r7aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2b z2bVar = r7aVar.I;
                if (z2bVar.getTitleTextView() != null) {
                    z2bVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
