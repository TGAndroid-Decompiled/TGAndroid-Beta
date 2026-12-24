package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class fz0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final sz0 f;

    public fz0(sz0 sz0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = sz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        sz0 sz0Var = this.f;
        kz0 kz0Var = sz0Var.H;
        pz0 pz0Var = sz0Var.b0;
        jz0 jz0Var = sz0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        sz0Var.l0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        sz0Var.k0 = floatValue;
        pz0Var.setAlpha(1.0f - floatValue);
        pz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * sz0Var.k0);
        float f = this.b;
        float f2 = sz0Var.l0;
        float f3 = this.c;
        jz0Var.setTranslationY(cn.V1(f, f3, f2));
        jz0Var.setTranslationX(cn.V1(this.d, 0.0f, sz0Var.l0));
        sz0Var.q0.setTranslationX(cn.V1(this.e, 0.0f, sz0Var.l0));
        sz0Var.r0.setAlpha(sz0Var.k0);
        sz0Var.f.invalidate();
        kz0Var.setViewPortHeightOffset(jz0Var.getTranslationY() - f3);
        kz0Var.l(false, false);
        sz0Var.H();
    }
}
