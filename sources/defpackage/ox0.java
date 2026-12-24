package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class ox0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final by0 f;

    public ox0(by0 by0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = by0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        by0 by0Var = this.f;
        tx0 tx0Var = by0Var.E;
        yx0 yx0Var = by0Var.Y;
        sx0 sx0Var = by0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        by0Var.i0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        by0Var.h0 = floatValue;
        yx0Var.setAlpha(1.0f - floatValue);
        yx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * by0Var.h0);
        float f = this.b;
        float f2 = by0Var.i0;
        float f3 = this.c;
        sx0Var.setTranslationY(bm.V1(f, f3, f2));
        sx0Var.setTranslationX(bm.V1(this.d, 0.0f, by0Var.i0));
        by0Var.n0.setTranslationX(bm.V1(this.e, 0.0f, by0Var.i0));
        by0Var.o0.setAlpha(by0Var.h0);
        by0Var.f.invalidate();
        tx0Var.setViewPortHeightOffset(sx0Var.getTranslationY() - f3);
        tx0Var.l(false, false);
        by0Var.H();
    }
}
