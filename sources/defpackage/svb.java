package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class svb extends AnimatorListenerAdapter {
    public final byte a;
    public final nwb b;

    public svb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nwb nwbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nwbVar.z0.invalidate();
                nwbVar.y0[1].setVisibility(8);
                nwbVar.e2 = null;
                return;
            case 1:
                nwbVar.D0 = null;
                return;
            case 2:
                if (nwbVar.F0.getTag() == null) {
                    nwbVar.F0.setVisibility(4);
                }
                nwbVar.J0 = null;
                return;
            case 3:
                if (nwbVar.G0.getTag() == null) {
                    nwbVar.G0.setVisibility(4);
                }
                nwbVar.K0 = null;
                return;
            case 4:
                hi1 hi1Var = nwbVar.j2;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) nwbVar.j2.getParent()).removeView(nwbVar.j2);
                    }
                    nwbVar.j2 = null;
                }
                nwbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!nwbVar.r1.b()) {
                    nwbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
