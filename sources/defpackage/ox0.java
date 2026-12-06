package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class ox0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final ay0 d;

    public ox0(ay0 ay0Var, boolean z, float f, float f2) {
        this.d = ay0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        ay0 ay0Var = this.d;
        sx0 sx0Var = ay0Var.E;
        xx0 xx0Var = ay0Var.Y;
        rx0 rx0Var = ay0Var.x;
        ay0Var.j0 = false;
        boolean z = this.a;
        if (!z) {
            ay0Var.I();
            ay0Var.L();
            float f2 = this.b;
            rx0Var.setForceOffsetY(f2 - ul.M(24.0f));
            rx0Var.setTopActionBarOffsetY(f2 - ul.M(24.0f));
            rx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - ay0Var.i0;
        } else {
            rx0Var.setForceOffsetY(-ul.M(24.0f));
            rx0Var.setTopActionBarOffsetY(-ul.M(24.0f));
            rx0Var.setSwipeOffsetY(0.0f);
            f = ay0Var.i0;
        }
        ay0Var.h0 = f;
        xx0Var.setAlpha(1.0f - f);
        xx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ay0Var.h0);
        ay0Var.o0.setAlpha(ay0Var.h0);
        if (z) {
            xx0Var.setVisibility(8);
        }
        rx0Var.setSwipeOffsetAnimationDisallowed(false);
        rx0Var.setTranslationX(ul.T1(this.c, 0.0f, ay0Var.i0));
        ay0Var.n0.setTranslationX(0.0f);
        ay0Var.f.invalidate();
        sx0Var.setViewPortHeightOffset(0.0f);
        sx0Var.l(true, true);
        ay0Var.H();
    }
}
