package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class fqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public fqc(Object obj, Object obj2, byte b) {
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
                view.setTranslationY(hl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-hl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 1:
                zqc zqcVar = (zqc) obj2;
                jnc jncVar = (jnc) obj;
                jncVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jncVar.c();
                int i = jncVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zqcVar.S) {
                    zqcVar.R.pause();
                    AnimatorSet animatorSet = zqcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((csc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((r12) obj).invalidate();
                return;
            default:
                jsc jscVar = (jsc) obj2;
                int i2 = jscVar.e;
                jscVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jscVar.c - i2)) + i2);
                int i3 = jscVar.f;
                jscVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jscVar.d - i3)) + i3);
                ((wqc) obj).invalidate();
                return;
        }
    }
}
