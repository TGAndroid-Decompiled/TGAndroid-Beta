package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;
public final class jr1 extends AnimatorListenerAdapter {
    public final byte a;
    public final hw1 b;

    public jr1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fs1 fs1Var;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                r rVar = hw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    hw1Var.q3.m();
                    hw1Var.q3.setVisibility(4);
                    return;
                }
                return;
            case 1:
                hw1Var.da = am.M(30.0f);
                hw1Var.O7();
                return;
            case 2:
                if (hw1Var.fragmentView != null && (fs1Var = hw1Var.A0) != null) {
                    fs1Var.invalidate();
                    hw1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 3:
                hw1Var.R.setVisibility(4);
                return;
            case 4:
                if (animator.equals(hw1Var.v3)) {
                    hw1Var.v3 = null;
                    return;
                }
                return;
            case 5:
                if (animator.equals(hw1Var.v3)) {
                    hw1Var.v3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(hw1Var.w3)) {
                    hw1Var.x3 = 1.0f;
                    hw1Var.Wc();
                    hw1Var.w3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(hw1Var.w3)) {
                    hw1Var.x3 = 0.0f;
                    hw1Var.Wc();
                    hw1Var.w3 = null;
                    return;
                }
                return;
            case 8:
                hw1Var.Z9 = false;
                if (animator.equals(hw1Var.v3)) {
                    hw1Var.v3 = null;
                    return;
                }
                return;
            case 9:
                hw1Var.h5 = null;
                return;
            case 10:
                hw1Var.hb = 1.0f;
                hw1Var.a0.setVisibility(4);
                hw1Var.d1.setVisibility(4);
                hw1Var.O7();
                return;
            default:
                hw1Var.hb = 0.0f;
                hw1Var.O7();
                return;
        }
    }
}
