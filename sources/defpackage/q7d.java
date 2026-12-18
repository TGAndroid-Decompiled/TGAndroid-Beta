package defpackage;

import android.animation.ValueAnimator;
public final class q7d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r7d b;

    public q7d(r7d r7dVar, byte b) {
        this.a = b;
        this.b = r7dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r7d r7dVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                r7dVar.d = intValue;
                r7dVar.e = intValue;
                r7dVar.f = intValue;
                r7dVar.h = intValue;
                r7dVar.n = intValue;
                r7dVar.invalidate();
                return;
            default:
                r7dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r7dVar.d = cm.X1(floatValue, r7dVar.J, cm.M(56.0f));
                r7dVar.e = cm.X1(floatValue, r7dVar.J, cm.M(36.0f));
                r7dVar.f = cm.X1(floatValue, r7dVar.J, cm.M(60.0f));
                r7dVar.h = cm.X1(floatValue, r7dVar.J, cm.M(36.0f));
                r7dVar.n = cm.X1(floatValue, r7dVar.J, cm.M(64.0f));
                r7dVar.r = cm.X1(floatValue, 0, cm.M(50.0f));
                r7dVar.s = cm.X1(floatValue, 0, cm.M(20.0f));
                r7dVar.w = cm.X1(floatValue, 0, 0);
                r7dVar.x = cm.X1(floatValue, 0, cm.M(-20.0f));
                r7dVar.y = cm.X1(floatValue, 0, cm.M(-40.0f));
                r7dVar.invalidate();
                return;
        }
    }
}
