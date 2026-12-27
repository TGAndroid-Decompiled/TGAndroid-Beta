package defpackage;

import android.animation.ValueAnimator;
public final class ite implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jte b;

    public ite(jte jteVar, byte b) {
        this.a = b;
        this.b = jteVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jte jteVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jteVar.d = intValue;
                jteVar.e = intValue;
                jteVar.f = intValue;
                jteVar.h = intValue;
                jteVar.n = intValue;
                jteVar.invalidate();
                return;
            default:
                jteVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jteVar.d = an.Y1(floatValue, jteVar.J, an.M(56.0f));
                jteVar.e = an.Y1(floatValue, jteVar.J, an.M(36.0f));
                jteVar.f = an.Y1(floatValue, jteVar.J, an.M(60.0f));
                jteVar.h = an.Y1(floatValue, jteVar.J, an.M(36.0f));
                jteVar.n = an.Y1(floatValue, jteVar.J, an.M(64.0f));
                jteVar.r = an.Y1(floatValue, 0, an.M(50.0f));
                jteVar.s = an.Y1(floatValue, 0, an.M(20.0f));
                jteVar.w = an.Y1(floatValue, 0, 0);
                jteVar.x = an.Y1(floatValue, 0, an.M(-20.0f));
                jteVar.y = an.Y1(floatValue, 0, an.M(-40.0f));
                jteVar.invalidate();
                return;
        }
    }
}
