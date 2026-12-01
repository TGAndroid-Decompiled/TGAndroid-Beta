package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class boc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public boc(View view, View view2) {
        this.a = (byte) 1;
        this.b = view;
        this.c = view2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((View) ((i7d) ((wm8) obj2).b).d.getParent()).invalidate();
                return;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 2:
                csc cscVar = (csc) obj2;
                noc nocVar = (noc) obj;
                nocVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nocVar.c();
                int i = nocVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && cscVar.S) {
                    cscVar.R.pause();
                    AnimatorSet animatorSet = cscVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((ftc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((b77) obj).invalidate();
                return;
            default:
                mtc mtcVar = (mtc) obj2;
                int i2 = mtcVar.e;
                mtcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (mtcVar.c - i2)) + i2);
                int i3 = mtcVar.f;
                mtcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (mtcVar.d - i3)) + i3);
                ((zrc) obj).invalidate();
                return;
        }
    }

    public boc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
