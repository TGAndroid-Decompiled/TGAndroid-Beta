package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class lya implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oya b;

    public lya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                oyaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oyaVar.d(oyaVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = b00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                oyaVar.A0 = x;
                FrameLayout frameLayout = oyaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(oyaVar.A0);
                oyaVar.invalidate();
                return;
            default:
                oyaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oyaVar.d(oyaVar.b0);
                return;
        }
    }
}
