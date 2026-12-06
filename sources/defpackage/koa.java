package defpackage;

import android.animation.ValueAnimator;
public final class koa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jpa b;
    public final oqa c;

    public koa(oqa oqaVar, jpa jpaVar, byte b) {
        this.a = b;
        this.c = oqaVar;
        this.b = jpaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jpa jpaVar = this.b;
        oqa oqaVar = this.c;
        switch (b) {
            case 0:
                oqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpaVar.h.invalidate();
                return;
            default:
                oqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpaVar.h.invalidate();
                return;
        }
    }
}
