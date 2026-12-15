package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class k4b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o4b b;

    public k4b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                o4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4bVar.d(o4bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                o4bVar.B0 = y;
                FrameLayout frameLayout = o4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(o4bVar.B0);
                o4bVar.invalidate();
                return;
            default:
                o4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4bVar.d(o4bVar.c0);
                return;
        }
    }
}
