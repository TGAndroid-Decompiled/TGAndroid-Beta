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
                qmb qmbVar = embVar.j0;
                qmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.V();
                return;
            default:
                qmb qmbVar2 = embVar.j0;
                qmbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar2.V();
                return;
        }
    }
}
