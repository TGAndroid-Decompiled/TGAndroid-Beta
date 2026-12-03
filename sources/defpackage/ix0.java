package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class ix0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final vx0 f;

    public ix0(vx0 vx0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = vx0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vx0 vx0Var = this.f;
        nx0 nx0Var = vx0Var.E;
        sx0 sx0Var = vx0Var.Y;
        mx0 mx0Var = vx0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        vx0Var.i0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        vx0Var.h0 = floatValue;
        sx0Var.setAlpha(1.0f - floatValue);
        sx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * vx0Var.h0);
        float f = this.b;
        float f2 = vx0Var.i0;
        float f3 = this.c;
        mx0Var.setTranslationY(pl.T1(f, f3, f2));
        mx0Var.setTranslationX(pl.T1(this.d, 0.0f, vx0Var.i0));
        vx0Var.n0.setTranslationX(pl.T1(this.e, 0.0f, vx0Var.i0));
        vx0Var.o0.setAlpha(vx0Var.h0);
        vx0Var.f.invalidate();
        nx0Var.setViewPortHeightOffset(mx0Var.getTranslationY() - f3);
        nx0Var.l(false, false);
        vx0Var.H();
    }
}
