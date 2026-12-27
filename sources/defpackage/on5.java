package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class on5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pm5 b;
    public final qn5 c;

    public on5(qn5 qn5Var, pm5 pm5Var, byte b) {
        this.a = b;
        this.c = qn5Var;
        this.b = pm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        qn5 qn5Var = this.c;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                qn5Var.R0 = null;
                pm5Var.I = false;
                pm5 pm5Var2 = qn5Var.I;
                if (pm5Var2 != null) {
                    if (pm5Var2.getParent() != null) {
                        qn5Var.removeView(qn5Var.I);
                        qn5Var.I.e();
                    }
                    qn5Var.I = null;
                    return;
                }
                return;
            case 1:
                qn5Var.y.e();
                qn5Var.r = null;
                pm5Var.r = false;
                if (!qn5Var.b) {
                    qn5Var.d();
                    qn5Var.H = null;
                    qn5Var.d = 0L;
                }
                if (qn5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                qn5Var.c = f;
                qn5Var.j();
                qn5Var.g(false);
                if (!qn5Var.b) {
                    qn5Var.o0.setVisibility(8);
                    qn5Var.p0.setVisibility(8);
                    qn5Var.i0.setVisibility(8);
                    qn5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (pm5Var.getParent() != null) {
                    qn5Var.removeView(pm5Var);
                    pm5Var.e();
                    return;
                }
                return;
            default:
                if (pm5Var.getParent() != null) {
                    qn5Var.removeView(pm5Var);
                    pm5Var.e();
                    return;
                }
                return;
        }
    }
}
