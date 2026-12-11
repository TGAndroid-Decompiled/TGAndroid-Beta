package defpackage;

import android.animation.ValueAnimator;
public final class lx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ox b;

    public lx(ox oxVar, byte b) {
        this.a = b;
        this.b = oxVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ox oxVar = this.b;
        switch (b) {
            case 0:
                oxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxVar.c.invalidate();
                oxVar.s();
                oxVar.r();
                return;
            case 1:
                oxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxVar.A();
                oxVar.s();
                oxVar.r();
                return;
            default:
                oxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!oxVar.n) {
                    oxVar.A();
                }
                oxVar.s();
                oxVar.r();
                return;
        }
    }
}
