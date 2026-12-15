package defpackage;

import android.animation.ValueAnimator;
public final class lz9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c0a b;

    public lz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                c0aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                c0aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0aVar.f.requestLayout();
                return;
            default:
                c0aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bva bvaVar = c0aVar.F;
                if (bvaVar.getTitleTextView() != null) {
                    bvaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
