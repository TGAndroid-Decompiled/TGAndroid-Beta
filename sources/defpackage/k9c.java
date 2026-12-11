package defpackage;

import android.animation.ValueAnimator;
public final class k9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m9c b;

    public k9c(m9c m9cVar, byte b) {
        this.a = b;
        this.b = m9cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m9c m9cVar = this.b;
        switch (b) {
            case 0:
                cp4 cp4Var = m9cVar.f;
                cp4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                cp4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                cp4Var.invalidate();
                return;
            default:
                m9cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m9cVar.h();
                return;
        }
    }
}
