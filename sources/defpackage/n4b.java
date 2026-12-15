package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class n4b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r4b b;

    public n4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4bVar.d(r4bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                r4bVar.B0 = y;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(r4bVar.B0);
                r4bVar.invalidate();
                return;
            default:
                r4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4bVar.d(r4bVar.c0);
                return;
        }
    }
}
