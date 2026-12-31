package defpackage;

import android.animation.ValueAnimator;
public final class s7f implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u7f b;

    public s7f(u7f u7fVar, byte b) {
        this.a = b;
        this.b = u7fVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u7f u7fVar = this.b;
        switch (b) {
            case 0:
                bd bdVar = u7fVar.f;
                bdVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                bdVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                bdVar.invalidate();
                return;
            default:
                u7fVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u7fVar.h();
                return;
        }
    }
}
