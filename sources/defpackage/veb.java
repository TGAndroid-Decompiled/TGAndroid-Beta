package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class veb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public veb(Object obj, Object obj2, byte b) {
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
                web webVar = (web) obj2;
                m95[] m95VarArr = (m95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < m95VarArr.length; i++) {
                    webVar.c[i] = (webVar.d[i] * floatValue) + ((1.0f - floatValue) * webVar.e[i]);
                }
                webVar.invalidate();
                return;
            case 1:
                epb epbVar = (epb) obj2;
                epbVar.getClass();
                ((dpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                epbVar.i();
                return;
            case 2:
                ((View) ((icd) ((hx8) obj2).b).d.getParent()).invalidate();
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
                ywc ywcVar = (ywc) obj2;
                ktc ktcVar = (ktc) obj;
                ktcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ktcVar.c();
                int i2 = ktcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && ywcVar.S) {
                    ywcVar.R.pause();
                    AnimatorSet animatorSet = ywcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((cyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((y97) obj).invalidate();
                return;
            default:
                jyc jycVar = (jyc) obj2;
                int i3 = jycVar.e;
                jycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jycVar.c - i3)) + i3);
                int i4 = jycVar.f;
                jycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jycVar.d - i4)) + i4);
                ((vwc) obj).invalidate();
                return;
        }
    }
}
