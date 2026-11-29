package defpackage;

import android.animation.ValueAnimator;
public final class f4c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h4c b;

    public f4c(h4c h4cVar, byte b) {
        this.a = b;
        this.b = h4cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h4c h4cVar = this.b;
        switch (b) {
            case 0:
                zc zcVar = h4cVar.f;
                zcVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.invalidate();
                return;
            default:
                h4cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h4cVar.h();
                return;
        }
    }
}
