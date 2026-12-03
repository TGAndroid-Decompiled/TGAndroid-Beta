package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class jx0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final vx0 d;

    public jx0(vx0 vx0Var, boolean z, float f, float f2) {
        this.d = vx0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        vx0 vx0Var = this.d;
        nx0 nx0Var = vx0Var.E;
        sx0 sx0Var = vx0Var.Y;
        mx0 mx0Var = vx0Var.x;
        vx0Var.j0 = false;
        boolean z = this.a;
        if (!z) {
            vx0Var.I();
            vx0Var.L();
            float f2 = this.b;
            mx0Var.setForceOffsetY(f2 - pl.M(24.0f));
            mx0Var.setTopActionBarOffsetY(f2 - pl.M(24.0f));
            mx0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - vx0Var.i0;
        } else {
            mx0Var.setForceOffsetY(-pl.M(24.0f));
            mx0Var.setTopActionBarOffsetY(-pl.M(24.0f));
            mx0Var.setSwipeOffsetY(0.0f);
            f = vx0Var.i0;
        }
        vx0Var.h0 = f;
        sx0Var.setAlpha(1.0f - f);
        sx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * vx0Var.h0);
        vx0Var.o0.setAlpha(vx0Var.h0);
        if (z) {
            sx0Var.setVisibility(8);
        }
        mx0Var.setSwipeOffsetAnimationDisallowed(false);
        mx0Var.setTranslationX(pl.T1(this.c, 0.0f, vx0Var.i0));
        vx0Var.n0.setTranslationX(0.0f);
        vx0Var.f.invalidate();
        nx0Var.setViewPortHeightOffset(0.0f);
        nx0Var.l(true, true);
        vx0Var.H();
    }
}
