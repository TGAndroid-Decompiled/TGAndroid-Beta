package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hi5 b;

    public gi5(hi5 hi5Var, byte b) {
        this.a = b;
        this.b = hi5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hi5 hi5Var = this.b;
        switch (b) {
            case 0:
                hi5Var.R0 = null;
                hi5Var.H.I = false;
                nh5 nh5Var = hi5Var.I;
                if (nh5Var != null) {
                    if (nh5Var.getParent() != null) {
                        hi5Var.removeView(hi5Var.I);
                        hi5Var.I.e();
                    }
                    hi5Var.I = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                hi5Var.N0 = null;
                hi5Var.M0 = 0.0f;
                hi5Var.invalidate();
                return;
            default:
                hi5Var.F0 = null;
                hi5Var.C0 = 1.0f;
                hi5Var.v0 = 0.0f;
                hi5Var.w0 = 0.0f;
                hi5Var.invalidate();
                return;
        }
    }
}
