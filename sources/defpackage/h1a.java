package defpackage;

import android.animation.ValueAnimator;
public final class h1a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y1a b;

    public h1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                y1aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                y1aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y1aVar.f.requestLayout();
                return;
            default:
                y1aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dxa dxaVar = y1aVar.F;
                if (dxaVar.getTitleTextView() != null) {
                    dxaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
