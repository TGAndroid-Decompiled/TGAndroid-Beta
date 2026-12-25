package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;
public final class cs1 extends AnimatorListenerAdapter {
    public final byte a;
    public final wx1 b;

    public cs1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        tt1 tt1Var;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.mb = 0.0f;
                wx1Var.T7();
                return;
            case 1:
                s sVar = wx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    wx1Var.u3.v();
                    wx1Var.u3.setVisibility(4);
                    return;
                }
                return;
            case 2:
                wx1Var.ia = cn.M(30.0f);
                wx1Var.T7();
                return;
            case 3:
                if (wx1Var.fragmentView != null && (tt1Var = wx1Var.E0) != null) {
                    tt1Var.invalidate();
                    wx1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 4:
                wx1Var.V.setVisibility(4);
                return;
            case 5:
                if (animator.equals(wx1Var.z3)) {
                    wx1Var.z3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(wx1Var.z3)) {
                    wx1Var.z3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(wx1Var.A3)) {
                    wx1Var.B3 = 1.0f;
                    wx1Var.id();
                    wx1Var.A3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(wx1Var.A3)) {
                    wx1Var.B3 = 0.0f;
                    wx1Var.id();
                    wx1Var.A3 = null;
                    return;
                }
                return;
            case 9:
                wx1Var.ea = false;
                if (animator.equals(wx1Var.z3)) {
                    wx1Var.z3 = null;
                    return;
                }
                return;
            case 10:
                wx1Var.l5 = null;
                return;
            default:
                wx1Var.mb = 1.0f;
                wx1Var.e0.setVisibility(4);
                wx1Var.h1.setVisibility(4);
                wx1Var.T7();
                return;
        }
    }
}
