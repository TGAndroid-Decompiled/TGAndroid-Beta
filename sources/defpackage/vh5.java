package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wh5 b;

    public vh5(wh5 wh5Var, byte b) {
        this.a = b;
        this.b = wh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wh5 wh5Var = this.b;
        switch (b) {
            case 0:
                wh5Var.O0 = null;
                wh5Var.E.F = false;
                vg5 vg5Var = wh5Var.F;
                if (vg5Var != null) {
                    if (vg5Var.getParent() != null) {
                        wh5Var.removeView(wh5Var.F);
                        wh5Var.F.e();
                    }
                    wh5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                wh5Var.K0 = null;
                wh5Var.J0 = 0.0f;
                wh5Var.invalidate();
                return;
            default:
                wh5Var.C0 = null;
                wh5Var.z0 = 1.0f;
                wh5Var.s0 = 0.0f;
                wh5Var.t0 = 0.0f;
                wh5Var.invalidate();
                return;
        }
    }
}
