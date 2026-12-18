package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
public final class hy0 extends AnimatorListenerAdapter {
    public final boolean a;
    public final float b;
    public final float c;
    public final ty0 d;

    public hy0(ty0 ty0Var, boolean z, float f, float f2) {
        this.d = ty0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        ty0 ty0Var = this.d;
        ly0 ly0Var = ty0Var.H;
        qy0 qy0Var = ty0Var.b0;
        ky0 ky0Var = ty0Var.x;
        ty0Var.m0 = false;
        boolean z = this.a;
        if (!z) {
            ty0Var.I();
            ty0Var.L();
            float f2 = this.b;
            ky0Var.setForceOffsetY(f2 - cm.M(24.0f));
            ky0Var.setTopActionBarOffsetY(f2 - cm.M(24.0f));
            ky0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - ty0Var.l0;
        } else {
            ky0Var.setForceOffsetY(-cm.M(24.0f));
            ky0Var.setTopActionBarOffsetY(-cm.M(24.0f));
            ky0Var.setSwipeOffsetY(0.0f);
            f = ty0Var.l0;
        }
        ty0Var.k0 = f;
        qy0Var.setAlpha(1.0f - f);
        qy0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ty0Var.k0);
        ty0Var.r0.setAlpha(ty0Var.k0);
        if (z) {
            qy0Var.setVisibility(8);
        }
        ky0Var.setSwipeOffsetAnimationDisallowed(false);
        ky0Var.setTranslationX(cm.U1(this.c, 0.0f, ty0Var.l0));
        ty0Var.q0.setTranslationX(0.0f);
        ty0Var.f.invalidate();
        ly0Var.setViewPortHeightOffset(0.0f);
        ly0Var.l(true, true);
        ty0Var.H();
    }
}
