package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class gz0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final sz0 d;

    public gz0(sz0 sz0Var, boolean z, float f, float f2) {
        this.d = sz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        sz0 sz0Var = this.d;
        kz0 kz0Var = sz0Var.H;
        pz0 pz0Var = sz0Var.b0;
        jz0 jz0Var = sz0Var.x;
        sz0Var.m0 = false;
        boolean z = this.a;
        if (!z) {
            sz0Var.I();
            sz0Var.L();
            float f2 = this.b;
            jz0Var.setForceOffsetY(f2 - cn.M(24.0f));
            jz0Var.setTopActionBarOffsetY(f2 - cn.M(24.0f));
            jz0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - sz0Var.l0;
        } else {
            jz0Var.setForceOffsetY(-cn.M(24.0f));
            jz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            jz0Var.setSwipeOffsetY(0.0f);
            f = sz0Var.l0;
        }
        sz0Var.k0 = f;
        pz0Var.setAlpha(1.0f - f);
        pz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * sz0Var.k0);
        sz0Var.r0.setAlpha(sz0Var.k0);
        if (z) {
            pz0Var.setVisibility(8);
        }
        jz0Var.setSwipeOffsetAnimationDisallowed(false);
        jz0Var.setTranslationX(cn.V1(this.c, 0.0f, sz0Var.l0));
        sz0Var.q0.setTranslationX(0.0f);
        sz0Var.f.invalidate();
        kz0Var.setViewPortHeightOffset(0.0f);
        kz0Var.l(true, true);
        sz0Var.H();
    }
}
