package defpackage;

import android.animation.ValueAnimator;
public final class o8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f9a b;

    public o8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                f9aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                f9aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.f.requestLayout();
                return;
            default:
                f9aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4b v4bVar = f9aVar.I;
                if (v4bVar.getTitleTextView() != null) {
                    v4bVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
