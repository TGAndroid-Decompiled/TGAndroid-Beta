package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;
public final class nq1 extends AnimatorListenerAdapter {
    public final byte a;
    public final yv1 b;

    public nq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cs1 cs1Var;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.nb = 0.0f;
                yv1Var.W7();
                return;
            case 1:
                s sVar = yv1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    yv1Var.u3.v();
                    yv1Var.u3.setVisibility(4);
                    return;
                }
                return;
            case 2:
                yv1Var.ja = nm.M(30.0f);
                yv1Var.W7();
                return;
            case 3:
                if (yv1Var.fragmentView != null && (cs1Var = yv1Var.E0) != null) {
                    cs1Var.invalidate();
                    yv1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 4:
                yv1Var.V.setVisibility(4);
                return;
            case 5:
                if (animator.equals(yv1Var.z3)) {
                    yv1Var.z3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(yv1Var.z3)) {
                    yv1Var.z3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(yv1Var.A3)) {
                    yv1Var.B3 = 1.0f;
                    yv1Var.md();
                    yv1Var.A3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(yv1Var.A3)) {
                    yv1Var.B3 = 0.0f;
                    yv1Var.md();
                    yv1Var.A3 = null;
                    return;
                }
                return;
            case 9:
                yv1Var.fa = false;
                if (animator.equals(yv1Var.z3)) {
                    yv1Var.z3 = null;
                    return;
                }
                return;
            case 10:
                yv1Var.m5 = null;
                return;
            default:
                yv1Var.nb = 1.0f;
                yv1Var.e0.setVisibility(4);
                yv1Var.h1.setVisibility(4);
                yv1Var.W7();
                return;
        }
    }
}
