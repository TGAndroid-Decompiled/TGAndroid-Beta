package defpackage;

import android.animation.ValueAnimator;
public final class mdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ndb b;

    public mdb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.b(valueAnimator);
                return;
            default:
                ndbVar.getClass();
                ndbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
