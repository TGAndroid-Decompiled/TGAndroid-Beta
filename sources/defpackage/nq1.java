package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;
public final class nq1 extends AnimatorListenerAdapter {
    public final byte a;
    public final ov1 b;

    public nq1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jr1 jr1Var;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    ov1Var.q3.m();
                    ov1Var.q3.setVisibility(4);
                    return;
                }
                return;
            case 1:
                ov1Var.Z9 = gl.M(30.0f);
                ov1Var.M7();
                return;
            case 2:
                if (ov1Var.fragmentView != null && (jr1Var = ov1Var.A0) != null) {
                    jr1Var.invalidate();
                    ov1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 3:
                ov1Var.R.setVisibility(4);
                return;
            case 4:
                if (animator.equals(ov1Var.v3)) {
                    ov1Var.v3 = null;
                    return;
                }
                return;
            case 5:
                if (animator.equals(ov1Var.v3)) {
                    ov1Var.v3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(ov1Var.w3)) {
                    ov1Var.x3 = 1.0f;
                    ov1Var.Rc();
                    ov1Var.w3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(ov1Var.w3)) {
                    ov1Var.x3 = 0.0f;
                    ov1Var.Rc();
                    ov1Var.w3 = null;
                    return;
                }
                return;
            case 8:
                ov1Var.h5 = null;
                return;
            case 9:
                ov1Var.db = 1.0f;
                ov1Var.a0.setVisibility(4);
                ov1Var.d1.setVisibility(4);
                ov1Var.M7();
                return;
            default:
                ov1Var.db = 0.0f;
                ov1Var.M7();
                return;
        }
    }
}
