package defpackage;

import android.animation.ValueAnimator;
public final class ckf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fkf b;

    public ckf(fkf fkfVar, byte b) {
        this.a = b;
        this.b = fkfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fkf fkfVar = this.b;
        switch (b) {
            case 0:
                fkfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fkfVar.invalidate();
                return;
            case 1:
                fkfVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fkfVar.invalidate();
                return;
            case 2:
                fkfVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fkfVar.invalidate();
                return;
            default:
                fkfVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fkfVar.invalidate();
                return;
        }
    }
}
