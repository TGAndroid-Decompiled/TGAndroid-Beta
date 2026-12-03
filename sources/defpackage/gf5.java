package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ge5 b;
    public final if5 c;

    public gf5(if5 if5Var, ge5 ge5Var, byte b) {
        this.a = b;
        this.c = if5Var;
        this.b = ge5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        if5 if5Var = this.c;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                if5Var.O0 = null;
                ge5Var.F = false;
                ge5 ge5Var2 = if5Var.F;
                if (ge5Var2 != null) {
                    if (ge5Var2.getParent() != null) {
                        if5Var.removeView(if5Var.F);
                        if5Var.F.e();
                    }
                    if5Var.F = null;
                    return;
                }
                return;
            case 1:
                if5Var.y.e();
                if5Var.r = null;
                ge5Var.r = false;
                if (!if5Var.b) {
                    if5Var.d();
                    if5Var.E = null;
                    if5Var.d = 0L;
                }
                if (if5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                if5Var.c = f;
                if5Var.j();
                if5Var.g(false);
                if (!if5Var.b) {
                    if5Var.l0.setVisibility(8);
                    if5Var.m0.setVisibility(8);
                    if5Var.f0.setVisibility(8);
                    if5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ge5Var.getParent() != null) {
                    if5Var.removeView(ge5Var);
                    ge5Var.e();
                    return;
                }
                return;
            default:
                if (ge5Var.getParent() != null) {
                    if5Var.removeView(ge5Var);
                    ge5Var.e();
                    return;
                }
                return;
        }
    }
}
