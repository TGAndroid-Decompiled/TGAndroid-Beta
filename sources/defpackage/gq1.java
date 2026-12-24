package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;
public final class gq1 extends AnimatorListenerAdapter {
    public final byte a;
    public final zv1 b;

    public gq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yr1 yr1Var;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.ib = 0.0f;
                zv1Var.L7();
                return;
            case 1:
                r rVar = zv1Var.r3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    zv1Var.r3.m();
                    zv1Var.r3.setVisibility(4);
                    return;
                }
                return;
            case 2:
                zv1Var.ea = bm.M(30.0f);
                zv1Var.L7();
                return;
            case 3:
                if (zv1Var.fragmentView != null && (yr1Var = zv1Var.B0) != null) {
                    yr1Var.invalidate();
                    zv1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 4:
                zv1Var.S.setVisibility(4);
                return;
            case 5:
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.w3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.w3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(zv1Var.x3)) {
                    zv1Var.y3 = 1.0f;
                    zv1Var.Yc();
                    zv1Var.x3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(zv1Var.x3)) {
                    zv1Var.y3 = 0.0f;
                    zv1Var.Yc();
                    zv1Var.x3 = null;
                    return;
                }
                return;
            case 9:
                zv1Var.aa = false;
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.w3 = null;
                    return;
                }
                return;
            case 10:
                zv1Var.i5 = null;
                return;
            default:
                zv1Var.ib = 1.0f;
                zv1Var.b0.setVisibility(4);
                zv1Var.e1.setVisibility(4);
                zv1Var.L7();
                return;
        }
    }
}
