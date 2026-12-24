package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class mac extends AnimatorListenerAdapter {
    public final byte a;
    public final hbc b;

    public mac(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hbcVar.C0.invalidate();
                hbcVar.B0[1].setVisibility(8);
                hbcVar.h2 = null;
                return;
            case 1:
                hbcVar.G0 = null;
                return;
            case 2:
                if (hbcVar.I0.getTag() == null) {
                    hbcVar.I0.setVisibility(4);
                }
                hbcVar.M0 = null;
                return;
            case 3:
                if (hbcVar.J0.getTag() == null) {
                    hbcVar.J0.setVisibility(4);
                }
                hbcVar.N0 = null;
                return;
            case 4:
                kk1 kk1Var = hbcVar.m2;
                if (kk1Var != null) {
                    if (kk1Var.getParent() != null) {
                        ((ViewGroup) hbcVar.m2.getParent()).removeView(hbcVar.m2);
                    }
                    hbcVar.m2 = null;
                }
                hbcVar.o2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!hbcVar.u1.a()) {
                    hbcVar.W1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
