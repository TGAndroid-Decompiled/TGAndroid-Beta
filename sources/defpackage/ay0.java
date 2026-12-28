package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class ay0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ny0 f;

    public ay0(ny0 ny0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = ny0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ny0 ny0Var = this.f;
        fy0 fy0Var = ny0Var.H;
        ky0 ky0Var = ny0Var.b0;
        ey0 ey0Var = ny0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ny0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        ny0Var.k0 = floatValue;
        ky0Var.setAlpha(1.0f - floatValue);
        ky0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ny0Var.k0);
        float f = this.b;
        float f2 = ny0Var.l0;
        float f3 = this.c;
        ey0Var.setTranslationY(nm.V1(f, f3, f2));
        ey0Var.setTranslationX(nm.V1(this.d, 0.0f, ny0Var.l0));
        ny0Var.q0.setTranslationX(nm.V1(this.e, 0.0f, ny0Var.l0));
        ny0Var.r0.setAlpha(ny0Var.k0);
        ny0Var.f.invalidate();
        fy0Var.setViewPortHeightOffset(ey0Var.getTranslationY() - f3);
        fy0Var.l(false, false);
        ny0Var.H();
    }
}
