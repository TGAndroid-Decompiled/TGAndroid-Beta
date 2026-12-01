package defpackage;

import android.animation.ValueAnimator;
public final class ktc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mtc b;

    public ktc(mtc mtcVar, byte b) {
        this.a = b;
        this.b = mtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mtc mtcVar = this.b;
        switch (b) {
            case 0:
                mtcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtcVar.k.invalidate();
                if (mtcVar.n > 1.0f && mtcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    mtcVar.r = ofInt;
                    ofInt.addUpdateListener(new ktc(mtcVar, (byte) 2));
                    mtcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    mtcVar.r.start();
                    return;
                }
                return;
            case 1:
                mtcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mtcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (mtcVar.i <= mtcVar.o / 2) {
                    intValue = -intValue;
                }
                mtcVar.p = intValue;
                mtcVar.k.invalidate();
                return;
        }
    }
}
