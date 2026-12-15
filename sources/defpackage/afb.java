package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class afb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public afb(Object obj, Object obj2, byte b) {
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
                bfb bfbVar = (bfb) obj2;
                p95[] p95VarArr = (p95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < p95VarArr.length; i++) {
                    bfbVar.c[i] = (bfbVar.d[i] * floatValue) + ((1.0f - floatValue) * bfbVar.e[i]);
                }
                bfbVar.invalidate();
                return;
            case 1:
                ppb ppbVar = (ppb) obj2;
                ppbVar.getClass();
                ((opb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ppbVar.i();
                return;
            case 2:
                ((View) ((tcd) ((lx8) obj2).b).d.getParent()).invalidate();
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
                jxc jxcVar = (jxc) obj2;
                utc utcVar = (utc) obj;
                utcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                utcVar.c();
                int i2 = utcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && jxcVar.S) {
                    jxcVar.R.pause();
                    AnimatorSet animatorSet = jxcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((nyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ca7) obj).invalidate();
                return;
            default:
                uyc uycVar = (uyc) obj2;
                int i3 = uycVar.e;
                uycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (uycVar.c - i3)) + i3);
                int i4 = uycVar.f;
                uycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (uycVar.d - i4)) + i4);
                ((gxc) obj).invalidate();
                return;
        }
    }
}
