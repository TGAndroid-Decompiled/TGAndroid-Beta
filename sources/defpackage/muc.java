package defpackage;

import android.animation.ValueAnimator;
public final class muc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ouc b;

    public muc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                oucVar.getClass();
                oucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                oucVar.U.c();
                return;
            case 1:
                oucVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oucVar.invalidate();
                oucVar.U.c();
                return;
            case 2:
                oucVar.getClass();
                oucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                oucVar.U.c();
                return;
            case 3:
                oucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                return;
            case 4:
                oucVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                return;
            default:
                oucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                return;
        }
    }
}
