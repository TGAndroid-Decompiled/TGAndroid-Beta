package defpackage;

import android.animation.ValueAnimator;
public final class jqb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qqb b;
    public final float c;
    public final float d;

    public jqb(qqb qqbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = qqbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        qqb qqbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqbVar.setScrollY((int) an.V1(f2, 0.0f, floatValue));
                pqb pqbVar = qqbVar.e0;
                pqbVar.x = an.V1(f, 0.0f, floatValue);
                pqbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqbVar.setScrollY((int) an.V1(f2, Math.min((qqbVar.getMeasuredHeight() - qqbVar.x0) - an.M(64.0f), qqbVar.u0.getBottom() - qqbVar.getMeasuredHeight()), floatValue2));
                pqb pqbVar2 = qqbVar.e0;
                pqbVar2.x = an.V1(f, 1.0f, floatValue2);
                pqbVar2.invalidate();
                return;
        }
    }
}
