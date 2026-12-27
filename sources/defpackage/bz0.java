package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class bz0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final nz0 d;

    public bz0(nz0 nz0Var, boolean z, float f, float f2) {
        this.d = nz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        nz0 nz0Var = this.d;
        fz0 fz0Var = nz0Var.H;
        kz0 kz0Var = nz0Var.b0;
        ez0 ez0Var = nz0Var.x;
        nz0Var.m0 = false;
        boolean z = this.a;
        if (!z) {
            nz0Var.I();
            nz0Var.L();
            float f2 = this.b;
            ez0Var.setForceOffsetY(f2 - an.M(24.0f));
            ez0Var.setTopActionBarOffsetY(f2 - an.M(24.0f));
            ez0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - nz0Var.l0;
        } else {
            ez0Var.setForceOffsetY(-an.M(24.0f));
            ez0Var.setTopActionBarOffsetY(-an.M(24.0f));
            ez0Var.setSwipeOffsetY(0.0f);
            f = nz0Var.l0;
        }
        nz0Var.k0 = f;
        kz0Var.setAlpha(1.0f - f);
        kz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * nz0Var.k0);
        nz0Var.r0.setAlpha(nz0Var.k0);
        if (z) {
            kz0Var.setVisibility(8);
        }
        ez0Var.setSwipeOffsetAnimationDisallowed(false);
        ez0Var.setTranslationX(an.V1(this.c, 0.0f, nz0Var.l0));
        nz0Var.q0.setTranslationX(0.0f);
        nz0Var.f.invalidate();
        fz0Var.setViewPortHeightOffset(0.0f);
        fz0Var.l(true, true);
        nz0Var.H();
    }
}
