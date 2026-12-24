package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class feb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ieb b;

    public feb(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                iebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iebVar.d(iebVar.f0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = y50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                iebVar.E0 = y;
                FrameLayout frameLayout = iebVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(iebVar.E0);
                iebVar.invalidate();
                return;
            default:
                iebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iebVar.d(iebVar.f0);
                return;
        }
    }
}
