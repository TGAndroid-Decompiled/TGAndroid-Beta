package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class un5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vn5 b;

    public un5(vn5 vn5Var, byte b) {
        this.a = b;
        this.b = vn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vn5 vn5Var = this.b;
        switch (b) {
            case 0:
                vn5Var.R0 = null;
                vn5Var.H.I = false;
                um5 um5Var = vn5Var.I;
                if (um5Var != null) {
                    if (um5Var.getParent() != null) {
                        vn5Var.removeView(vn5Var.I);
                        vn5Var.I.e();
                    }
                    vn5Var.I = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                vn5Var.N0 = null;
                vn5Var.M0 = 0.0f;
                vn5Var.invalidate();
                return;
            default:
                vn5Var.F0 = null;
                vn5Var.C0 = 1.0f;
                vn5Var.v0 = 0.0f;
                vn5Var.w0 = 0.0f;
                vn5Var.invalidate();
                return;
        }
    }
}
