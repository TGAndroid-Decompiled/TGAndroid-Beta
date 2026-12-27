package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qn5 b;

    public pn5(qn5 qn5Var, byte b) {
        this.a = b;
        this.b = qn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qn5 qn5Var = this.b;
        switch (b) {
            case 0:
                qn5Var.R0 = null;
                qn5Var.H.I = false;
                pm5 pm5Var = qn5Var.I;
                if (pm5Var != null) {
                    if (pm5Var.getParent() != null) {
                        qn5Var.removeView(qn5Var.I);
                        qn5Var.I.e();
                    }
                    qn5Var.I = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                qn5Var.N0 = null;
                qn5Var.M0 = 0.0f;
                qn5Var.invalidate();
                return;
            default:
                qn5Var.F0 = null;
                qn5Var.C0 = 1.0f;
                qn5Var.v0 = 0.0f;
                qn5Var.w0 = 0.0f;
                qn5Var.invalidate();
                return;
        }
    }
}
