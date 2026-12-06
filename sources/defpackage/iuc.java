package defpackage;

import android.animation.ValueAnimator;
public final class iuc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final juc b;

    public iuc(juc jucVar, byte b) {
        this.a = b;
        this.b = jucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        juc jucVar = this.b;
        switch (b) {
            case 0:
                jucVar.getClass();
                jucVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.a(jucVar.S, jucVar.T);
                return;
            default:
                jucVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.invalidate();
                return;
        }
    }
}
