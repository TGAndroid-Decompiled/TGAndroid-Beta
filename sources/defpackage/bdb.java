package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class bdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public bdb(Object obj, Object obj2, byte b) {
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
                cdb cdbVar = (cdb) obj2;
                cb5[] cb5VarArr = (cb5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < cb5VarArr.length; i++) {
                    cdbVar.c[i] = (cdbVar.d[i] * floatValue) + ((1.0f - floatValue) * cdbVar.e[i]);
                }
                cdbVar.invalidate();
                return;
            case 1:
                onb onbVar = (onb) obj2;
                onbVar.getClass();
                ((nnb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                onbVar.i();
                return;
            case 2:
                ((View) ((kzf) ((afe) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(nm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-nm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                yjf yjfVar = (yjf) obj2;
                jgf jgfVar = (jgf) obj;
                jgfVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jgfVar.c();
                int i2 = jgfVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && yjfVar.V) {
                    yjfVar.U.pause();
                    AnimatorSet animatorSet = yjfVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((elf) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((z97) obj).invalidate();
                return;
            default:
                klf klfVar = (klf) obj2;
                int i3 = klfVar.e;
                klfVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (klfVar.c - i3)) + i3);
                int i4 = klfVar.f;
                klfVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (klfVar.d - i4)) + i4);
                ((vjf) obj).invalidate();
                return;
        }
    }
}
