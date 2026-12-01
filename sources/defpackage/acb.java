package defpackage;

import android.animation.ValueAnimator;
public final class acb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hcb b;
    public final float c;
    public final float d;

    public acb(hcb hcbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = hcbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hcbVar.setScrollY((int) gl.S1(f2, 0.0f, floatValue));
                gcb gcbVar = hcbVar.b0;
                gcbVar.x = gl.S1(f, 0.0f, floatValue);
                gcbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hcbVar.setScrollY((int) gl.S1(f2, Math.min((hcbVar.getMeasuredHeight() - hcbVar.u0) - gl.M(64.0f), hcbVar.r0.getBottom() - hcbVar.getMeasuredHeight()), floatValue2));
                gcb gcbVar2 = hcbVar.b0;
                gcbVar2.x = gl.S1(f, 1.0f, floatValue2);
                gcbVar2.invalidate();
                return;
        }
    }
}
