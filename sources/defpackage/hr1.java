package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;
public final class hr1 extends AnimatorListenerAdapter {
    public final byte a;
    public final gw1 b;

    public hr1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        es1 es1Var;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                r rVar = gw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    gw1Var.q3.m();
                    gw1Var.q3.setVisibility(4);
                    return;
                }
                return;
            case 1:
                gw1Var.ca = bm.M(30.0f);
                gw1Var.K7();
                return;
            case 2:
                if (gw1Var.fragmentView != null && (es1Var = gw1Var.A0) != null) {
                    es1Var.invalidate();
                    gw1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 3:
                gw1Var.R.setVisibility(4);
                return;
            case 4:
                if (animator.equals(gw1Var.v3)) {
                    gw1Var.v3 = null;
                    return;
                }
                return;
            case 5:
                if (animator.equals(gw1Var.v3)) {
                    gw1Var.v3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(gw1Var.w3)) {
                    gw1Var.x3 = 1.0f;
                    gw1Var.Uc();
                    gw1Var.w3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(gw1Var.w3)) {
                    gw1Var.x3 = 0.0f;
                    gw1Var.Uc();
                    gw1Var.w3 = null;
                    return;
                }
                return;
            case 8:
                gw1Var.Y9 = false;
                if (animator.equals(gw1Var.v3)) {
                    gw1Var.v3 = null;
                    return;
                }
                return;
            case 9:
                gw1Var.h5 = null;
                return;
            case 10:
                gw1Var.gb = 1.0f;
                gw1Var.a0.setVisibility(4);
                gw1Var.d1.setVisibility(4);
                gw1Var.K7();
                return;
            default:
                gw1Var.gb = 0.0f;
                gw1Var.K7();
                return;
        }
    }
}
