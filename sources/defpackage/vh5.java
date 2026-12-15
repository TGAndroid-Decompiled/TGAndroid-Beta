package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wg5 b;
    public final xh5 c;

    public vh5(xh5 xh5Var, wg5 wg5Var, byte b) {
        this.a = b;
        this.c = xh5Var;
        this.b = wg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        xh5 xh5Var = this.c;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.O0 = null;
                wg5Var.F = false;
                wg5 wg5Var2 = xh5Var.F;
                if (wg5Var2 != null) {
                    if (wg5Var2.getParent() != null) {
                        xh5Var.removeView(xh5Var.F);
                        xh5Var.F.e();
                    }
                    xh5Var.F = null;
                    return;
                }
                return;
            case 1:
                xh5Var.y.e();
                xh5Var.r = null;
                wg5Var.r = false;
                if (!xh5Var.b) {
                    xh5Var.d();
                    xh5Var.E = null;
                    xh5Var.d = 0L;
                }
                if (xh5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xh5Var.c = f;
                xh5Var.j();
                xh5Var.g(false);
                if (!xh5Var.b) {
                    xh5Var.l0.setVisibility(8);
                    xh5Var.m0.setVisibility(8);
                    xh5Var.f0.setVisibility(8);
                    xh5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (wg5Var.getParent() != null) {
                    xh5Var.removeView(wg5Var);
                    wg5Var.e();
                    return;
                }
                return;
            default:
                if (wg5Var.getParent() != null) {
                    xh5Var.removeView(wg5Var);
                    wg5Var.e();
                    return;
                }
                return;
        }
    }
}
