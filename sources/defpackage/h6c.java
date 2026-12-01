package defpackage;

import android.animation.ValueAnimator;
public final class h6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j6c b;

    public h6c(j6c j6cVar, byte b) {
        this.a = b;
        this.b = j6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j6c j6cVar = this.b;
        switch (b) {
            case 0:
                vn4 vn4Var = j6cVar.f;
                vn4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                vn4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                vn4Var.invalidate();
                return;
            default:
                j6cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j6cVar.h();
                return;
        }
    }
}
