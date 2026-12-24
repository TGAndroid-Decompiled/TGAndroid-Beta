package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class qm2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public qm2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um2 um2Var = (um2) obj2;
                sm2 sm2Var = (sm2) obj;
                um2.b(floatValue, sm2Var);
                um2Var.a(floatValue, sm2Var, false);
                um2Var.invalidateSelf();
                return;
            case 1:
                lnb lnbVar = (lnb) obj2;
                lnbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lnbVar.invalidate();
                ((bda) obj).invalidate();
                return;
            default:
                ((z5d) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
