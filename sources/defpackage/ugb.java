package defpackage;

import android.animation.ValueAnimator;
public final class ugb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bhb b;
    public final float c;
    public final float d;

    public ugb(bhb bhbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = bhbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        bhb bhbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bhbVar.setScrollY((int) bm.U1(f2, 0.0f, floatValue));
                ahb ahbVar = bhbVar.b0;
                ahbVar.x = bm.U1(f, 0.0f, floatValue);
                ahbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bhbVar.setScrollY((int) bm.U1(f2, Math.min((bhbVar.getMeasuredHeight() - bhbVar.u0) - bm.M(64.0f), bhbVar.r0.getBottom() - bhbVar.getMeasuredHeight()), floatValue2));
                ahb ahbVar2 = bhbVar.b0;
                ahbVar2.x = bm.U1(f, 1.0f, floatValue2);
                ahbVar2.invalidate();
                return;
        }
    }
}
