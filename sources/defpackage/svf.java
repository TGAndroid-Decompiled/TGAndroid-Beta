package defpackage;

import android.animation.ValueAnimator;
public final class svf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tvf b;

    public svf(tvf tvfVar, byte b) {
        this.a = b;
        this.b = tvfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tvf tvfVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tvfVar.d = intValue;
                tvfVar.e = intValue;
                tvfVar.f = intValue;
                tvfVar.h = intValue;
                tvfVar.n = intValue;
                tvfVar.invalidate();
                return;
            default:
                tvfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tvfVar.d = pm.Y1(floatValue, tvfVar.J, pm.M(56.0f));
                tvfVar.e = pm.Y1(floatValue, tvfVar.J, pm.M(36.0f));
                tvfVar.f = pm.Y1(floatValue, tvfVar.J, pm.M(60.0f));
                tvfVar.h = pm.Y1(floatValue, tvfVar.J, pm.M(36.0f));
                tvfVar.n = pm.Y1(floatValue, tvfVar.J, pm.M(64.0f));
                tvfVar.r = pm.Y1(floatValue, 0, pm.M(50.0f));
                tvfVar.s = pm.Y1(floatValue, 0, pm.M(20.0f));
                tvfVar.w = pm.Y1(floatValue, 0, 0);
                tvfVar.x = pm.Y1(floatValue, 0, pm.M(-20.0f));
                tvfVar.y = pm.Y1(floatValue, 0, pm.M(-40.0f));
                tvfVar.invalidate();
                return;
        }
    }
}
