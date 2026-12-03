package defpackage;

import android.animation.ValueAnimator;
public final class ucb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bdb b;
    public final float c;
    public final float d;

    public ucb(bdb bdbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = bdbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        bdb bdbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdbVar.setScrollY((int) pl.T1(f2, 0.0f, floatValue));
                adb adbVar = bdbVar.b0;
                adbVar.x = pl.T1(f, 0.0f, floatValue);
                adbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdbVar.setScrollY((int) pl.T1(f2, Math.min((bdbVar.getMeasuredHeight() - bdbVar.u0) - pl.M(64.0f), bdbVar.r0.getBottom() - bdbVar.getMeasuredHeight()), floatValue2));
                adb adbVar2 = bdbVar.b0;
                adbVar2.x = pl.T1(f, 1.0f, floatValue2);
                adbVar2.invalidate();
                return;
        }
    }
}
