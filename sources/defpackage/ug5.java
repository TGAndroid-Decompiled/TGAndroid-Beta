package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ug5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wg5 b;

    public ug5(wg5 wg5Var, byte b) {
        this.a = b;
        this.b = wg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                wg5Var.F = false;
                wg5Var.invalidate();
                return;
            case 1:
                vg5 vg5Var = wg5Var.b0;
                if (!wg5Var.W) {
                    f = 1.0f;
                }
                wg5Var.a0 = f;
                vg5Var.setAlpha(f);
                if (wg5Var.W) {
                    i = 8;
                }
                vg5Var.setVisibility(i);
                wg5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                wg5Var.H0 = null;
                sg5 sg5Var = wg5Var.a;
                sg5Var.setRotationY(0.0f);
                if (!wg5Var.I0) {
                    sg5Var.d.a();
                    return;
                }
                return;
            case 3:
                wg5Var.F = false;
                return;
            default:
                wg5Var.F = false;
                return;
        }
    }
}
