package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class kob implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public kob(Object obj, Object obj2, byte b) {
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
                lob lobVar = (lob) obj2;
                gf5[] gf5VarArr = (gf5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < gf5VarArr.length; i++) {
                    lobVar.c[i] = (lobVar.d[i] * floatValue) + ((1.0f - floatValue) * lobVar.e[i]);
                }
                lobVar.invalidate();
                return;
            case 1:
                mzb mzbVar = (mzb) obj2;
                mzbVar.getClass();
                ((lzb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzbVar.i();
                return;
            case 2:
                ((View) ((a9f) ((qs8) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(an.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-an.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                mte mteVar = (mte) obj2;
                upe upeVar = (upe) obj;
                upeVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                upeVar.c();
                int i2 = upeVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && mteVar.V) {
                    mteVar.U.pause();
                    AnimatorSet animatorSet = mteVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((rue) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((xg7) obj).invalidate();
                return;
            default:
                yue yueVar = (yue) obj2;
                int i3 = yueVar.e;
                yueVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yueVar.c - i3)) + i3);
                int i4 = yueVar.f;
                yueVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yueVar.d - i4)) + i4);
                ((jte) obj).invalidate();
                return;
        }
    }
}
