package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class jdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public jdb(Object obj, Object obj2, byte b) {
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
                kdb kdbVar = (kdb) obj2;
                v85[] v85VarArr = (v85[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < v85VarArr.length; i++) {
                    kdbVar.c[i] = (kdbVar.d[i] * floatValue) + ((1.0f - floatValue) * kdbVar.e[i]);
                }
                kdbVar.invalidate();
                return;
            case 1:
                tnb tnbVar = (tnb) obj2;
                tnbVar.getClass();
                ((snb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnbVar.i();
                return;
            case 2:
                ((View) ((oad) ((uj9) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(am.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-am.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                evc evcVar = (evc) obj2;
                rrc rrcVar = (rrc) obj;
                rrcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rrcVar.c();
                int i2 = rrcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && evcVar.S) {
                    evcVar.R.pause();
                    AnimatorSet animatorSet = evcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((jwc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((d97) obj).invalidate();
                return;
            default:
                qwc qwcVar = (qwc) obj2;
                int i3 = qwcVar.e;
                qwcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (qwcVar.c - i3)) + i3);
                int i4 = qwcVar.f;
                qwcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (qwcVar.d - i4)) + i4);
                ((bvc) obj).invalidate();
                return;
        }
    }
}
