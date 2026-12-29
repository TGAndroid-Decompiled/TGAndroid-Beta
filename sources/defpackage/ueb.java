package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class ueb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ueb(Object obj, Object obj2, byte b) {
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
                veb vebVar = (veb) obj2;
                eb5[] eb5VarArr = (eb5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < eb5VarArr.length; i++) {
                    vebVar.c[i] = (vebVar.d[i] * floatValue) + ((1.0f - floatValue) * vebVar.e[i]);
                }
                vebVar.invalidate();
                return;
            case 1:
                wpb wpbVar = (wpb) obj2;
                wpbVar.getClass();
                ((vpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpbVar.i();
                return;
            case 2:
                ((View) ((e3g) ((whe) obj2).b).d.getParent()).invalidate();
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
                tnf tnfVar = (tnf) obj2;
                gkf gkfVar = (gkf) obj;
                gkfVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gkfVar.c();
                int i2 = gkfVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && tnfVar.V) {
                    tnfVar.U.pause();
                    AnimatorSet animatorSet = tnfVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((yof) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fb7) obj).invalidate();
                return;
            default:
                epf epfVar = (epf) obj2;
                int i3 = epfVar.e;
                epfVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (epfVar.c - i3)) + i3);
                int i4 = epfVar.f;
                epfVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (epfVar.d - i4)) + i4);
                ((qnf) obj).invalidate();
                return;
        }
    }
}
