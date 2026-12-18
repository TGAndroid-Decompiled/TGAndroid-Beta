package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class icb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lcb b;

    public icb(lcb lcbVar, byte b) {
        this.a = b;
        this.b = lcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lcb lcbVar = this.b;
        switch (b) {
            case 0:
                lcbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lcbVar.d(lcbVar.f0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = y40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                lcbVar.E0 = y;
                FrameLayout frameLayout = lcbVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(lcbVar.E0);
                lcbVar.invalidate();
                return;
            default:
                lcbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lcbVar.d(lcbVar.f0);
                return;
        }
    }
}
