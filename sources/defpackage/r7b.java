package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class r7b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public r7b(Object obj, Object obj2, byte b) {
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
                s7b s7bVar = (s7b) obj2;
                k85[] k85VarArr = (k85[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < k85VarArr.length; i++) {
                    s7bVar.c[i] = (s7bVar.d[i] * floatValue) + ((1.0f - floatValue) * s7bVar.e[i]);
                }
                s7bVar.invalidate();
                return;
            case 1:
                lib libVar = (lib) obj2;
                libVar.getClass();
                ((kib) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                libVar.i();
                return;
            case 2:
                ((View) ((uag) ((m59) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(pm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-pm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                wvf wvfVar = (wvf) obj2;
                ksf ksfVar = (ksf) obj;
                ksfVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ksfVar.c();
                int i2 = ksfVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && wvfVar.V) {
                    wvfVar.U.pause();
                    AnimatorSet animatorSet = wvfVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((bxf) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((e77) obj).invalidate();
                return;
            default:
                hxf hxfVar = (hxf) obj2;
                int i3 = hxfVar.e;
                hxfVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (hxfVar.c - i3)) + i3);
                int i4 = hxfVar.f;
                hxfVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (hxfVar.d - i4)) + i4);
                ((tvf) obj).invalidate();
                return;
        }
    }
}
