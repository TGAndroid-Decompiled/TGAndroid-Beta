package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;
public final class lr1 extends AnimatorListenerAdapter {
    public final byte a;
    public final kw1 b;

    public lr1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hs1 hs1Var;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                r rVar = kw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    kw1Var.q3.m();
                    kw1Var.q3.setVisibility(4);
                    return;
                }
                return;
            case 1:
                kw1Var.Z9 = bm.M(30.0f);
                kw1Var.N7();
                return;
            case 2:
                if (kw1Var.fragmentView != null && (hs1Var = kw1Var.A0) != null) {
                    hs1Var.invalidate();
                    kw1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 3:
                kw1Var.R.setVisibility(4);
                return;
            case 4:
                if (animator.equals(kw1Var.v3)) {
                    kw1Var.v3 = null;
                    return;
                }
                return;
            case 5:
                if (animator.equals(kw1Var.v3)) {
                    kw1Var.v3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(kw1Var.w3)) {
                    kw1Var.x3 = 1.0f;
                    kw1Var.Vc();
                    kw1Var.w3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(kw1Var.w3)) {
                    kw1Var.x3 = 0.0f;
                    kw1Var.Vc();
                    kw1Var.w3 = null;
                    return;
                }
                return;
            case 8:
                kw1Var.h5 = null;
                return;
            case 9:
                kw1Var.db = 1.0f;
                kw1Var.a0.setVisibility(4);
                kw1Var.d1.setVisibility(4);
                kw1Var.N7();
                return;
            default:
                kw1Var.db = 0.0f;
                kw1Var.N7();
                return;
        }
    }
}
