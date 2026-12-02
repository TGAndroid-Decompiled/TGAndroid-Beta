package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;
public final class ar1 extends AnimatorListenerAdapter {
    public final byte a;
    public final bw1 b;

    public ar1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wr1 wr1Var;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    bw1Var.q3.m();
                    bw1Var.q3.setVisibility(4);
                    return;
                }
                return;
            case 1:
                bw1Var.Z9 = ol.M(30.0f);
                bw1Var.N7();
                return;
            case 2:
                if (bw1Var.fragmentView != null && (wr1Var = bw1Var.A0) != null) {
                    wr1Var.invalidate();
                    bw1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 3:
                bw1Var.R.setVisibility(4);
                return;
            case 4:
                if (animator.equals(bw1Var.v3)) {
                    bw1Var.v3 = null;
                    return;
                }
                return;
            case 5:
                if (animator.equals(bw1Var.v3)) {
                    bw1Var.v3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(bw1Var.w3)) {
                    bw1Var.x3 = 1.0f;
                    bw1Var.Tc();
                    bw1Var.w3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(bw1Var.w3)) {
                    bw1Var.x3 = 0.0f;
                    bw1Var.Tc();
                    bw1Var.w3 = null;
                    return;
                }
                return;
            case 8:
                bw1Var.h5 = null;
                return;
            case 9:
                bw1Var.db = 1.0f;
                bw1Var.a0.setVisibility(4);
                bw1Var.d1.setVisibility(4);
                bw1Var.N7();
                return;
            default:
                bw1Var.db = 0.0f;
                bw1Var.N7();
                return;
        }
    }
}
