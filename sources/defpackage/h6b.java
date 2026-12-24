package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class h6b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k6b b;

    public h6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.d(k6bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                k6bVar.B0 = y;
                FrameLayout frameLayout = k6bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(k6bVar.B0);
                k6bVar.invalidate();
                return;
            default:
                k6bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.d(k6bVar.c0);
                return;
        }
    }
}
