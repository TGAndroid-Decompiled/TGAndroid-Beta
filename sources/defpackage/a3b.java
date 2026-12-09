package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class a3b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d3b b;

    public a3b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d3bVar.d(d3bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = k10.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                d3bVar.B0 = x;
                FrameLayout frameLayout = d3bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(d3bVar.B0);
                d3bVar.invalidate();
                return;
            default:
                d3bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d3bVar.d(d3bVar.c0);
                return;
        }
    }
}
