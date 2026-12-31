package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class qx0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final cy0 d;

    public qx0(cy0 cy0Var, boolean z, float f, float f2) {
        this.d = cy0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        cy0 cy0Var = this.d;
        ux0 ux0Var = cy0Var.H;
        zx0 zx0Var = cy0Var.b0;
        tx0 tx0Var = cy0Var.x;
        cy0Var.m0 = false;
        boolean z = this.a;
        if (!z) {
            cy0Var.I();
            cy0Var.L();
            float f2 = this.b;
            tx0Var.setForceOffsetY(f2 - pm.M(24.0f));
            tx0Var.setTopActionBarOffsetY(f2 - pm.M(24.0f));
            tx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - cy0Var.l0;
        } else {
            tx0Var.setForceOffsetY(-pm.M(24.0f));
            tx0Var.setTopActionBarOffsetY(-pm.M(24.0f));
            tx0Var.setSwipeOffsetY(0.0f);
            f = cy0Var.l0;
        }
        cy0Var.k0 = f;
        zx0Var.setAlpha(1.0f - f);
        zx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * cy0Var.k0);
        cy0Var.r0.setAlpha(cy0Var.k0);
        if (z) {
            zx0Var.setVisibility(8);
        }
        tx0Var.setSwipeOffsetAnimationDisallowed(false);
        tx0Var.setTranslationX(pm.V1(this.c, 0.0f, cy0Var.l0));
        cy0Var.q0.setTranslationX(0.0f);
        cy0Var.f.invalidate();
        ux0Var.setViewPortHeightOffset(0.0f);
        ux0Var.l(true, true);
        cy0Var.H();
    }
}
