package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ii5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jh5 b;
    public final ki5 c;

    public ii5(ki5 ki5Var, jh5 jh5Var, byte b) {
        this.a = b;
        this.c = ki5Var;
        this.b = jh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        ki5 ki5Var = this.c;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                ki5Var.O0 = null;
                jh5Var.F = false;
                jh5 jh5Var2 = ki5Var.F;
                if (jh5Var2 != null) {
                    if (jh5Var2.getParent() != null) {
                        ki5Var.removeView(ki5Var.F);
                        ki5Var.F.e();
                    }
                    ki5Var.F = null;
                    return;
                }
                return;
            case 1:
                ki5Var.y.e();
                ki5Var.r = null;
                jh5Var.r = false;
                if (!ki5Var.b) {
                    ki5Var.d();
                    ki5Var.E = null;
                    ki5Var.d = 0L;
                }
                if (ki5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ki5Var.c = f;
                ki5Var.j();
                ki5Var.g(false);
                if (!ki5Var.b) {
                    ki5Var.l0.setVisibility(8);
                    ki5Var.m0.setVisibility(8);
                    ki5Var.f0.setVisibility(8);
                    ki5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (jh5Var.getParent() != null) {
                    ki5Var.removeView(jh5Var);
                    jh5Var.e();
                    return;
                }
                return;
            default:
                if (jh5Var.getParent() != null) {
                    ki5Var.removeView(jh5Var);
                    jh5Var.e();
                    return;
                }
                return;
        }
    }
}
