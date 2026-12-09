package defpackage;

import android.animation.ValueAnimator;
public final class cvb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dvb b;

    public cvb(dvb dvbVar, byte b) {
        this.a = b;
        this.b = dvbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dvb dvbVar = this.b;
        switch (b) {
            case 0:
                dvbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.invalidate();
                return;
            case 1:
                dvbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.invalidate();
                return;
            case 2:
                dvbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.s = floatValue;
                dvbVar.x = (int) ((dvbVar.h * floatValue) + 0.0f);
                dvbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.w = floatValue2;
                int i = dvbVar.r;
                dvbVar.y = i + ((int) Math.ceil((dvbVar.n - i) * floatValue2));
                dvbVar.invalidate();
                return;
        }
    }
}
