package defpackage;

import android.animation.ValueAnimator;
public final class oz9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f0a b;

    public oz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                f0aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                f0aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0aVar.f.requestLayout();
                return;
            default:
                f0aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eva evaVar = f0aVar.F;
                if (evaVar.getTitleTextView() != null) {
                    evaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
