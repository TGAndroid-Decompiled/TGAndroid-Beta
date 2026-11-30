package defpackage;

import android.animation.ValueAnimator;
public final class hsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jsc b;

    public hsc(jsc jscVar, byte b) {
        this.a = b;
        this.b = jscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jsc jscVar = this.b;
        switch (b) {
            case 0:
                jscVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jscVar.k.invalidate();
                if (jscVar.n > 1.0f && jscVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(hl.M(12.0f), 0);
                    jscVar.r = ofInt;
                    ofInt.addUpdateListener(new hsc(jscVar, (byte) 2));
                    jscVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jscVar.r.start();
                    return;
                }
                return;
            case 1:
                jscVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jscVar.i <= jscVar.o / 2) {
                    intValue = -intValue;
                }
                jscVar.p = intValue;
                jscVar.k.invalidate();
                return;
        }
    }
}
