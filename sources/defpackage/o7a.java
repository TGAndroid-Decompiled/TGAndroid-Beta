package defpackage;

import android.animation.ValueAnimator;
public final class o7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f8a b;

    public o7a(f8a f8aVar, byte b) {
        this.a = b;
        this.b = f8aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f8a f8aVar = this.b;
        switch (b) {
            case 0:
                f8aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                f8aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                f8aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f8aVar.f.requestLayout();
                return;
            default:
                f8aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3b v3bVar = f8aVar.I;
                if (v3bVar.getTitleTextView() != null) {
                    v3bVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
