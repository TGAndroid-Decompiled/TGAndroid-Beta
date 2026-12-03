package defpackage;

import android.animation.ValueAnimator;
public final class vsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wsc b;

    public vsc(wsc wscVar, byte b) {
        this.a = b;
        this.b = wscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wsc wscVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wscVar.d = intValue;
                wscVar.e = intValue;
                wscVar.f = intValue;
                wscVar.h = intValue;
                wscVar.n = intValue;
                wscVar.invalidate();
                return;
            default:
                wscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wscVar.d = pl.W1(floatValue, wscVar.G, pl.M(56.0f));
                wscVar.e = pl.W1(floatValue, wscVar.G, pl.M(36.0f));
                wscVar.f = pl.W1(floatValue, wscVar.G, pl.M(60.0f));
                wscVar.h = pl.W1(floatValue, wscVar.G, pl.M(36.0f));
                wscVar.n = pl.W1(floatValue, wscVar.G, pl.M(64.0f));
                wscVar.r = pl.W1(floatValue, 0, pl.M(50.0f));
                wscVar.s = pl.W1(floatValue, 0, pl.M(20.0f));
                wscVar.w = pl.W1(floatValue, 0, 0);
                wscVar.x = pl.W1(floatValue, 0, pl.M(-20.0f));
                wscVar.y = pl.W1(floatValue, 0, pl.M(-40.0f));
                wscVar.invalidate();
                return;
        }
    }
}
