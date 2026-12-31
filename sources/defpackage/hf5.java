package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qe5 b;
    public final jf5 c;

    public hf5(jf5 jf5Var, qe5 qe5Var, byte b) {
        this.a = b;
        this.c = jf5Var;
        this.b = qe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        jf5 jf5Var = this.c;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                jf5Var.R0 = null;
                qe5Var.I = false;
                qe5 qe5Var2 = jf5Var.I;
                if (qe5Var2 != null) {
                    if (qe5Var2.getParent() != null) {
                        jf5Var.removeView(jf5Var.I);
                        jf5Var.I.e();
                    }
                    jf5Var.I = null;
                    return;
                }
                return;
            case 1:
                jf5Var.y.e();
                jf5Var.r = null;
                qe5Var.r = false;
                if (!jf5Var.b) {
                    jf5Var.d();
                    jf5Var.H = null;
                    jf5Var.d = 0L;
                }
                if (jf5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jf5Var.c = f;
                jf5Var.j();
                jf5Var.g(false);
                if (!jf5Var.b) {
                    jf5Var.o0.setVisibility(8);
                    jf5Var.p0.setVisibility(8);
                    jf5Var.i0.setVisibility(8);
                    jf5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (qe5Var.getParent() != null) {
                    jf5Var.removeView(qe5Var);
                    qe5Var.e();
                    return;
                }
                return;
            default:
                if (qe5Var.getParent() != null) {
                    jf5Var.removeView(qe5Var);
                    qe5Var.e();
                    return;
                }
                return;
        }
    }
}
