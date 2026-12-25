package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class fz0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final rz0 d;

    public fz0(rz0 rz0Var, boolean z, float f, float f2) {
        this.d = rz0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        rz0 rz0Var = this.d;
        jz0 jz0Var = rz0Var.H;
        oz0 oz0Var = rz0Var.b0;
        iz0 iz0Var = rz0Var.x;
        rz0Var.m0 = false;
        boolean z = this.a;
        if (!z) {
            rz0Var.I();
            rz0Var.L();
            float f2 = this.b;
            iz0Var.setForceOffsetY(f2 - cn.M(24.0f));
            iz0Var.setTopActionBarOffsetY(f2 - cn.M(24.0f));
            iz0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - rz0Var.l0;
        } else {
            iz0Var.setForceOffsetY(-cn.M(24.0f));
            iz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            iz0Var.setSwipeOffsetY(0.0f);
            f = rz0Var.l0;
        }
        rz0Var.k0 = f;
        oz0Var.setAlpha(1.0f - f);
        oz0Var.setTranslationY((-a.getCurrentActionBarHeight()) * rz0Var.k0);
        rz0Var.r0.setAlpha(rz0Var.k0);
        if (z) {
            oz0Var.setVisibility(8);
        }
        iz0Var.setSwipeOffsetAnimationDisallowed(false);
        iz0Var.setTranslationX(cn.V1(this.c, 0.0f, rz0Var.l0));
        rz0Var.q0.setTranslationX(0.0f);
        rz0Var.f.invalidate();
        jz0Var.setViewPortHeightOffset(0.0f);
        jz0Var.l(true, true);
        rz0Var.H();
    }
}
