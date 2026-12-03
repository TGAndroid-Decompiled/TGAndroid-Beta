package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class apc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public apc(View view, View view2) {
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
                ((View) ((h8d) ((yc9) obj2).b).d.getParent()).invalidate();
                return;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(pl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-pl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 2:
                zsc zscVar = (zsc) obj2;
                mpc mpcVar = (mpc) obj;
                mpcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mpcVar.c();
                int i = mpcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zscVar.S) {
                    zscVar.R.pause();
                    AnimatorSet animatorSet = zscVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((cuc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((v77) obj).invalidate();
                return;
            default:
                juc jucVar = (juc) obj2;
                int i2 = jucVar.e;
                jucVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jucVar.c - i2)) + i2);
                int i3 = jucVar.f;
                jucVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jucVar.d - i3)) + i3);
                ((wsc) obj).invalidate();
                return;
        }
    }

    public apc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
