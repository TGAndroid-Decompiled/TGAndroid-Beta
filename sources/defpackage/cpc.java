package defpackage;

import android.animation.ValueAnimator;
public final class cpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dpc b;

    public cpc(dpc dpcVar, byte b) {
        this.a = b;
        this.b = dpcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dpc dpcVar = this.b;
        switch (b) {
            case 0:
                dpcVar.getClass();
                dpcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dpcVar.a(dpcVar.S, dpcVar.T);
                return;
            default:
                dpcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dpcVar.invalidate();
                return;
        }
    }
}
