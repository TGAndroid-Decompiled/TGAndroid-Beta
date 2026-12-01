package defpackage;

import android.animation.ValueAnimator;
public final class e6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g6c b;

    public e6c(g6c g6cVar, byte b) {
        this.a = b;
        this.b = g6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g6c g6cVar = this.b;
        switch (b) {
            case 0:
                un4 un4Var = g6cVar.f;
                un4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                un4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                un4Var.invalidate();
                return;
            default:
                g6cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6cVar.h();
                return;
        }
    }
}
