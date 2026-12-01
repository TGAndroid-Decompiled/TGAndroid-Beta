package defpackage;

import android.animation.ValueAnimator;
public final class gsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jsc b;

    public gsc(jsc jscVar, byte b) {
        this.a = b;
        this.b = jscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jsc jscVar = this.b;
        switch (b) {
            case 0:
                jscVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jscVar.invalidate();
                return;
            case 1:
                jscVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.invalidate();
                return;
            case 2:
                jscVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.invalidate();
                return;
            default:
                jscVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.invalidate();
                return;
        }
    }
}
