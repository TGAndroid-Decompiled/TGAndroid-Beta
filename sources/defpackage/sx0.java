package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class sx0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final fy0 f;

    public sx0(fy0 fy0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = fy0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        fy0 fy0Var = this.f;
        xx0 xx0Var = fy0Var.E;
        cy0 cy0Var = fy0Var.Y;
        wx0 wx0Var = fy0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fy0Var.i0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        fy0Var.h0 = floatValue;
        cy0Var.setAlpha(1.0f - floatValue);
        cy0Var.setTranslationY((-a.getCurrentActionBarHeight()) * fy0Var.h0);
        float f = this.b;
        float f2 = fy0Var.i0;
        float f3 = this.c;
        wx0Var.setTranslationY(bm.U1(f, f3, f2));
        wx0Var.setTranslationX(bm.U1(this.d, 0.0f, fy0Var.i0));
        fy0Var.n0.setTranslationX(bm.U1(this.e, 0.0f, fy0Var.i0));
        fy0Var.o0.setAlpha(fy0Var.h0);
        fy0Var.f.invalidate();
        xx0Var.setViewPortHeightOffset(wx0Var.getTranslationY() - f3);
        xx0Var.l(false, false);
        fy0Var.H();
    }
}
