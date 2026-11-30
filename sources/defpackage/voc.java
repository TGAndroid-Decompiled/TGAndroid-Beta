package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class voc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public voc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 1:
                ppc ppcVar = (ppc) obj2;
                bmc bmcVar = (bmc) obj;
                bmcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bmcVar.c();
                int i = bmcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && ppcVar.S) {
                    ppcVar.R.pause();
                    AnimatorSet animatorSet = ppcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((sqc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((r12) obj).invalidate();
                return;
            default:
                zqc zqcVar = (zqc) obj2;
                int i2 = zqcVar.e;
                zqcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zqcVar.c - i2)) + i2);
                int i3 = zqcVar.f;
                zqcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zqcVar.d - i3)) + i3);
                ((mpc) obj).invalidate();
                return;
        }
    }
}
