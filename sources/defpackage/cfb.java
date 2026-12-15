package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class cfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cfb(Object obj, Object obj2, byte b) {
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
                dfb dfbVar = (dfb) obj2;
                r95[] r95VarArr = (r95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < r95VarArr.length; i++) {
                    dfbVar.c[i] = (dfbVar.d[i] * floatValue) + ((1.0f - floatValue) * dfbVar.e[i]);
                }
                dfbVar.invalidate();
                return;
            case 1:
                rpb rpbVar = (rpb) obj2;
                rpbVar.getClass();
                ((qpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rpbVar.i();
                return;
            case 2:
                ((View) ((vcd) ((nx8) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(bm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-bm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                lxc lxcVar = (lxc) obj2;
                wtc wtcVar = (wtc) obj;
                wtcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wtcVar.c();
                int i2 = wtcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && lxcVar.S) {
                    lxcVar.R.pause();
                    AnimatorSet animatorSet = lxcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((pyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fa7) obj).invalidate();
                return;
            default:
                wyc wycVar = (wyc) obj2;
                int i3 = wycVar.e;
                wycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (wycVar.c - i3)) + i3);
                int i4 = wycVar.f;
                wycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (wycVar.d - i4)) + i4);
                ((ixc) obj).invalidate();
                return;
        }
    }
}
