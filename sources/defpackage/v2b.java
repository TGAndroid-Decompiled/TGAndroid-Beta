package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class v2b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y2b b;

    public v2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y2bVar.d(y2bVar.f0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = h50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                y2bVar.E0 = y;
                FrameLayout frameLayout = y2bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(y2bVar.E0);
                y2bVar.invalidate();
                return;
            default:
                y2bVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y2bVar.d(y2bVar.f0);
                return;
        }
    }
}
