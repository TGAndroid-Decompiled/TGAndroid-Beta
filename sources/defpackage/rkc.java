package defpackage;

import android.animation.ValueAnimator;
public final class rkc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tkc b;

    public rkc(tkc tkcVar, byte b) {
        this.a = b;
        this.b = tkcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tkc tkcVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = tkcVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                return;
            default:
                tkcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tkcVar.h();
                return;
        }
    }
}
