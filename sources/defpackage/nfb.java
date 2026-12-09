package defpackage;

import android.animation.ValueAnimator;
public final class nfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ufb b;
    public final float c;
    public final float d;

    public nfb(ufb ufbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = ufbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ufbVar.setScrollY((int) bm.U1(f2, 0.0f, floatValue));
                tfb tfbVar = ufbVar.b0;
                tfbVar.x = bm.U1(f, 0.0f, floatValue);
                tfbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ufbVar.setScrollY((int) bm.U1(f2, Math.min((ufbVar.getMeasuredHeight() - ufbVar.u0) - bm.M(64.0f), ufbVar.r0.getBottom() - ufbVar.getMeasuredHeight()), floatValue2));
                tfb tfbVar2 = ufbVar.b0;
                tfbVar2.x = bm.U1(f, 1.0f, floatValue2);
                tfbVar2.invalidate();
                return;
        }
    }
}
