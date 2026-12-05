package defpackage;

import android.animation.ValueAnimator;
public final class suc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vuc b;

    public suc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vucVar.invalidate();
                return;
            case 1:
                vucVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                return;
            case 2:
                vucVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                return;
            default:
                vucVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                return;
        }
    }
}
