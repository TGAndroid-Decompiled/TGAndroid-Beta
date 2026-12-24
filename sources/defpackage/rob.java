package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class rob implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public rob(Object obj, Object obj2, byte b) {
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
                sob sobVar = (sob) obj2;
                of5[] of5VarArr = (of5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < of5VarArr.length; i++) {
                    sobVar.c[i] = (sobVar.d[i] * floatValue) + ((1.0f - floatValue) * sobVar.e[i]);
                }
                sobVar.invalidate();
                return;
            case 1:
                tzb tzbVar = (tzb) obj2;
                tzbVar.getClass();
                ((szb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzbVar.i();
                return;
            case 2:
                ((View) ((vpd) ((r39) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(cn.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-cn.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                gad gadVar = (gad) obj2;
                o6d o6dVar = (o6d) obj;
                o6dVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                o6dVar.c();
                int i2 = o6dVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && gadVar.V) {
                    gadVar.U.pause();
                    AnimatorSet animatorSet = gadVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((kbd) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((hh7) obj).invalidate();
                return;
            default:
                rbd rbdVar = (rbd) obj2;
                int i3 = rbdVar.e;
                rbdVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (rbdVar.c - i3)) + i3);
                int i4 = rbdVar.f;
                rbdVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (rbdVar.d - i4)) + i4);
                ((dad) obj).invalidate();
                return;
        }
    }
}
