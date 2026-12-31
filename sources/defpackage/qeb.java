package defpackage;

import android.animation.ValueAnimator;
public final class qeb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final teb b;

    public qeb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                efb efbVar = tebVar.m0;
                efbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.V();
                return;
            default:
                efb efbVar2 = tebVar.m0;
                efbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar2.V();
                return;
        }
    }
}
