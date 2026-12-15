package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vg5 b;

    public tg5(vg5 vg5Var, byte b) {
        this.a = b;
        this.b = vg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                vg5Var.F = false;
                vg5Var.invalidate();
                return;
            case 1:
                ug5 ug5Var = vg5Var.b0;
                if (!vg5Var.W) {
                    f = 1.0f;
                }
                vg5Var.a0 = f;
                ug5Var.setAlpha(f);
                if (vg5Var.W) {
                    i = 8;
                }
                ug5Var.setVisibility(i);
                vg5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                vg5Var.H0 = null;
                rg5 rg5Var = vg5Var.a;
                rg5Var.setRotationY(0.0f);
                if (!vg5Var.I0) {
                    rg5Var.d.a();
                    return;
                }
                return;
            case 3:
                vg5Var.F = false;
                return;
            default:
                vg5Var.F = false;
                return;
        }
    }
}
