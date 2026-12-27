package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class az0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final nz0 f;

    public az0(nz0 nz0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = nz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        nz0 nz0Var = this.f;
        fz0 fz0Var = nz0Var.H;
        kz0 kz0Var = nz0Var.b0;
        ez0 ez0Var = nz0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        nz0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        nz0Var.k0 = floatValue;
        kz0Var.setAlpha(1.0f - floatValue);
        kz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * nz0Var.k0);
        float f = this.b;
        float f2 = nz0Var.l0;
        float f3 = this.c;
        ez0Var.setTranslationY(an.V1(f, f3, f2));
        ez0Var.setTranslationX(an.V1(this.d, 0.0f, nz0Var.l0));
        nz0Var.q0.setTranslationX(an.V1(this.e, 0.0f, nz0Var.l0));
        nz0Var.r0.setAlpha(nz0Var.k0);
        nz0Var.f.invalidate();
        fz0Var.setViewPortHeightOffset(ez0Var.getTranslationY() - f3);
        fz0Var.l(false, false);
        nz0Var.H();
    }
}
