package defpackage;

import android.animation.ValueAnimator;
public final class ahb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hhb b;
    public final float c;
    public final float d;

    public ahb(hhb hhbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = hhbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        hhb hhbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hhbVar.setScrollY((int) bm.U1(f2, 0.0f, floatValue));
                ghb ghbVar = hhbVar.b0;
                ghbVar.x = bm.U1(f, 0.0f, floatValue);
                ghbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hhbVar.setScrollY((int) bm.U1(f2, Math.min((hhbVar.getMeasuredHeight() - hhbVar.u0) - bm.M(64.0f), hhbVar.r0.getBottom() - hhbVar.getMeasuredHeight()), floatValue2));
                ghb ghbVar2 = hhbVar.b0;
                ghbVar2.x = bm.U1(f, 1.0f, floatValue2);
                ghbVar2.invalidate();
                return;
        }
    }
}
