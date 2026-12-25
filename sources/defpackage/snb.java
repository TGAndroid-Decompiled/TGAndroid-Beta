package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class snb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public snb(Object obj, Object obj2, byte b) {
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
                tnb tnbVar = (tnb) obj2;
                kf5[] kf5VarArr = (kf5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < kf5VarArr.length; i++) {
                    tnbVar.c[i] = (tnbVar.d[i] * floatValue) + ((1.0f - floatValue) * tnbVar.e[i]);
                }
                tnbVar.invalidate();
                return;
            case 1:
                myb mybVar = (myb) obj2;
                mybVar.getClass();
                ((lyb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mybVar.i();
                return;
            case 2:
                ((View) ((lod) ((r29) obj2).b).d.getParent()).invalidate();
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
                u8d u8dVar = (u8d) obj2;
                d5d d5dVar = (d5d) obj;
                d5dVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                d5dVar.c();
                int i2 = d5dVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && u8dVar.V) {
                    u8dVar.U.pause();
                    AnimatorSet animatorSet = u8dVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((aad) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((sg7) obj).invalidate();
                return;
            default:
                had hadVar = (had) obj2;
                int i3 = hadVar.e;
                hadVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (hadVar.c - i3)) + i3);
                int i4 = hadVar.f;
                hadVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (hadVar.d - i4)) + i4);
                ((r8d) obj).invalidate();
                return;
        }
    }
}
