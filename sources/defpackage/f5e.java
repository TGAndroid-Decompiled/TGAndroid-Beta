package defpackage;

import android.animation.ValueAnimator;
public final class f5e implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h5e b;

    public f5e(h5e h5eVar, byte b) {
        this.a = b;
        this.b = h5eVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h5e h5eVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = h5eVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                return;
            default:
                h5eVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h5eVar.h();
                return;
        }
    }
}
