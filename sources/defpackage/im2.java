package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class im2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public im2(Object obj, Object obj2, byte b) {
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
                mm2 mm2Var = (mm2) obj2;
                km2 km2Var = (km2) obj;
                mm2.b(floatValue, km2Var);
                mm2Var.a(floatValue, km2Var, false);
                mm2Var.invalidateSelf();
                return;
            case 1:
                enb enbVar = (enb) obj2;
                enbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                enbVar.invalidate();
                ((tca) obj).invalidate();
                return;
            default:
                ((fpe) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
