package defpackage;

import android.animation.ValueAnimator;
public final class sob implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zob b;
    public final float c;
    public final float d;

    public sob(zob zobVar, float f, float f2, byte b) {
        this.a = b;
        this.b = zobVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        zob zobVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zobVar.setScrollY((int) cm.U1(f2, 0.0f, floatValue));
                yob yobVar = zobVar.e0;
                yobVar.x = cm.U1(f, 0.0f, floatValue);
                yobVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zobVar.setScrollY((int) cm.U1(f2, Math.min((zobVar.getMeasuredHeight() - zobVar.x0) - cm.M(64.0f), zobVar.u0.getBottom() - zobVar.getMeasuredHeight()), floatValue2));
                yob yobVar2 = zobVar.e0;
                yobVar2.x = cm.U1(f, 1.0f, floatValue2);
                yobVar2.invalidate();
                return;
        }
    }
}
