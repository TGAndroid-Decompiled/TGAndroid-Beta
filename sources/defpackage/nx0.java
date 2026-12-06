package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class nx0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ay0 f;

    public nx0(ay0 ay0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = ay0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ay0 ay0Var = this.f;
        sx0 sx0Var = ay0Var.E;
        xx0 xx0Var = ay0Var.Y;
        rx0 rx0Var = ay0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ay0Var.i0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        ay0Var.h0 = floatValue;
        xx0Var.setAlpha(1.0f - floatValue);
        xx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ay0Var.h0);
        float f = this.b;
        float f2 = ay0Var.i0;
        float f3 = this.c;
        rx0Var.setTranslationY(ul.T1(f, f3, f2));
        rx0Var.setTranslationX(ul.T1(this.d, 0.0f, ay0Var.i0));
        ay0Var.n0.setTranslationX(ul.T1(this.e, 0.0f, ay0Var.i0));
        ay0Var.o0.setAlpha(ay0Var.h0);
        ay0Var.f.invalidate();
        sx0Var.setViewPortHeightOffset(rx0Var.getTranslationY() - f3);
        sx0Var.l(false, false);
        ay0Var.H();
    }
}
