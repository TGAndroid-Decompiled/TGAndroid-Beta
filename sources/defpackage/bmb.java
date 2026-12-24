package defpackage;

import android.animation.ValueAnimator;
public final class bmb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final emb b;

    public bmb(emb embVar, byte b) {
        this.a = b;
        this.b = embVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        emb embVar = this.b;
        switch (b) {
            case 0:
                embVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                embVar.invalidate();
                return;
            case 1:
                embVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                embVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                embVar.invalidate();
                return;
        }
    }
}
