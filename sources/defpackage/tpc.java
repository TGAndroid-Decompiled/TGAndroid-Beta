package defpackage;

import android.animation.ValueAnimator;
public final class tpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wpc b;

    public tpc(wpc wpcVar, byte b) {
        this.a = b;
        this.b = wpcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wpc wpcVar = this.b;
        switch (b) {
            case 0:
                wpcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpcVar.invalidate();
                return;
            case 1:
                wpcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.invalidate();
                return;
            case 2:
                wpcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.invalidate();
                return;
            default:
                wpcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.invalidate();
                return;
        }
    }
}
