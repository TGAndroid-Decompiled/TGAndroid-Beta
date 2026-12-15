package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vg5 b;
    public final wh5 c;

    public uh5(wh5 wh5Var, vg5 vg5Var, byte b) {
        this.a = b;
        this.c = wh5Var;
        this.b = vg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        wh5 wh5Var = this.c;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                wh5Var.O0 = null;
                vg5Var.F = false;
                vg5 vg5Var2 = wh5Var.F;
                if (vg5Var2 != null) {
                    if (vg5Var2.getParent() != null) {
                        wh5Var.removeView(wh5Var.F);
                        wh5Var.F.e();
                    }
                    wh5Var.F = null;
                    return;
                }
                return;
            case 1:
                wh5Var.y.e();
                wh5Var.r = null;
                vg5Var.r = false;
                if (!wh5Var.b) {
                    wh5Var.d();
                    wh5Var.E = null;
                    wh5Var.d = 0L;
                }
                if (wh5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wh5Var.c = f;
                wh5Var.j();
                wh5Var.g(false);
                if (!wh5Var.b) {
                    wh5Var.l0.setVisibility(8);
                    wh5Var.m0.setVisibility(8);
                    wh5Var.f0.setVisibility(8);
                    wh5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (vg5Var.getParent() != null) {
                    wh5Var.removeView(vg5Var);
                    vg5Var.e();
                    return;
                }
                return;
            default:
                if (vg5Var.getParent() != null) {
                    wh5Var.removeView(vg5Var);
                    vg5Var.e();
                    return;
                }
                return;
        }
    }
}
