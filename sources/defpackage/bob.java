package defpackage;

import android.animation.ValueAnimator;
public final class bob implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eob b;

    public bob(eob eobVar, byte b) {
        this.a = b;
        this.b = eobVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eob eobVar = this.b;
        switch (b) {
            case 0:
                qob qobVar = eobVar.j0;
                qobVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar.V();
                return;
            default:
                qob qobVar2 = eobVar.j0;
                qobVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar2.V();
                return;
        }
    }
}
