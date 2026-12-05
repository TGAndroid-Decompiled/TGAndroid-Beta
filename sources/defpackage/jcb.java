package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class jcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public jcb(Object obj, Object obj2, byte b) {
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
                lcb lcbVar = (lcb) obj2;
                l75[] l75VarArr = (l75[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < l75VarArr.length; i++) {
                    lcbVar.c[i] = (lcbVar.d[i] * floatValue) + ((1.0f - floatValue) * lcbVar.e[i]);
                }
                lcbVar.invalidate();
                return;
            case 1:
                tmb tmbVar = (tmb) obj2;
                tmbVar.getClass();
                ((smb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmbVar.i();
                return;
            case 2:
                ((View) ((x9d) ((mc9) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(pl.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-pl.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                ouc oucVar = (ouc) obj2;
                brc brcVar = (brc) obj;
                brcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                brcVar.c();
                int i2 = brcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && oucVar.S) {
                    oucVar.R.pause();
                    AnimatorSet animatorSet = oucVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((rvc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((f87) obj).invalidate();
                return;
            default:
                yvc yvcVar = (yvc) obj2;
                int i3 = yvcVar.e;
                yvcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yvcVar.c - i3)) + i3);
                int i4 = yvcVar.f;
                yvcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yvcVar.d - i4)) + i4);
                ((luc) obj).invalidate();
                return;
        }
    }
}
