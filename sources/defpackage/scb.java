package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class scb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public scb(Object obj, Object obj2, byte b) {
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
                ucb ucbVar = (ucb) obj2;
                r75[] r75VarArr = (r75[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < r75VarArr.length; i++) {
                    ucbVar.c[i] = (ucbVar.d[i] * floatValue) + ((1.0f - floatValue) * ucbVar.e[i]);
                }
                ucbVar.invalidate();
                return;
            case 1:
                bnb bnbVar = (bnb) obj2;
                bnbVar.getClass();
                ((anb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bnbVar.i();
                return;
            case 2:
                ((View) ((dad) ((sg9) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(ul.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-ul.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                vuc vucVar = (vuc) obj2;
                irc ircVar = (irc) obj;
                ircVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ircVar.c();
                int i2 = ircVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && vucVar.S) {
                    vucVar.R.pause();
                    AnimatorSet animatorSet = vucVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((yvc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((l87) obj).invalidate();
                return;
            default:
                fwc fwcVar = (fwc) obj2;
                int i3 = fwcVar.e;
                fwcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (fwcVar.c - i3)) + i3);
                int i4 = fwcVar.f;
                fwcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (fwcVar.d - i4)) + i4);
                ((suc) obj).invalidate();
                return;
        }
    }
}
