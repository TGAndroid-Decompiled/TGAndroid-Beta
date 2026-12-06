package defpackage;

import android.animation.ValueAnimator;
public final class seb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zeb b;
    public final float c;
    public final float d;

    public seb(zeb zebVar, float f, float f2, byte b) {
        this.a = b;
        this.b = zebVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zebVar.setScrollY((int) ul.T1(f2, 0.0f, floatValue));
                yeb yebVar = zebVar.b0;
                yebVar.x = ul.T1(f, 0.0f, floatValue);
                yebVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zebVar.setScrollY((int) ul.T1(f2, Math.min((zebVar.getMeasuredHeight() - zebVar.u0) - ul.M(64.0f), zebVar.r0.getBottom() - zebVar.getMeasuredHeight()), floatValue2));
                yeb yebVar2 = zebVar.b0;
                yebVar2.x = ul.T1(f, 1.0f, floatValue2);
                yebVar2.invalidate();
                return;
        }
    }
}
