package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;
public final class es1 extends AnimatorListenerAdapter {
    public final byte a;
    public final yx1 b;

    public es1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vt1 vt1Var;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.mb = 0.0f;
                yx1Var.T7();
                return;
            case 1:
                s sVar = yx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    yx1Var.u3.v();
                    yx1Var.u3.setVisibility(4);
                    return;
                }
                return;
            case 2:
                yx1Var.ia = cn.M(30.0f);
                yx1Var.T7();
                return;
            case 3:
                if (yx1Var.fragmentView != null && (vt1Var = yx1Var.E0) != null) {
                    vt1Var.invalidate();
                    yx1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 4:
                yx1Var.V.setVisibility(4);
                return;
            case 5:
                if (animator.equals(yx1Var.z3)) {
                    yx1Var.z3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(yx1Var.z3)) {
                    yx1Var.z3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(yx1Var.A3)) {
                    yx1Var.B3 = 1.0f;
                    yx1Var.hd();
                    yx1Var.A3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(yx1Var.A3)) {
                    yx1Var.B3 = 0.0f;
                    yx1Var.hd();
                    yx1Var.A3 = null;
                    return;
                }
                return;
            case 9:
                yx1Var.ea = false;
                if (animator.equals(yx1Var.z3)) {
                    yx1Var.z3 = null;
                    return;
                }
                return;
            case 10:
                yx1Var.l5 = null;
                return;
            default:
                yx1Var.mb = 1.0f;
                yx1Var.e0.setVisibility(4);
                yx1Var.h1.setVisibility(4);
                yx1Var.T7();
                return;
        }
    }
}
