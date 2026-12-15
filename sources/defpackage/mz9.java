package defpackage;

import android.animation.ValueAnimator;
public final class mz9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d0a b;

    public mz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                d0aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                d0aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d0aVar.f.requestLayout();
                return;
            default:
                d0aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cva cvaVar = d0aVar.F;
                if (cvaVar.getTitleTextView() != null) {
                    cvaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
