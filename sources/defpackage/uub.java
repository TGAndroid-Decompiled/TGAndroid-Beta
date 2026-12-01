package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class uub extends AnimatorListenerAdapter {
    public final byte a;
    public final pvb b;

    public uub(pvb pvbVar, byte b) {
        this.a = b;
        this.b = pvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pvb pvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                pvbVar.z0.invalidate();
                pvbVar.y0[1].setVisibility(8);
                pvbVar.e2 = null;
                return;
            case 1:
                pvbVar.D0 = null;
                return;
            case 2:
                if (pvbVar.F0.getTag() == null) {
                    pvbVar.F0.setVisibility(4);
                }
                pvbVar.J0 = null;
                return;
            case 3:
                if (pvbVar.G0.getTag() == null) {
                    pvbVar.G0.setVisibility(4);
                }
                pvbVar.K0 = null;
                return;
            case 4:
                uh1 uh1Var = pvbVar.j2;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) pvbVar.j2.getParent()).removeView(pvbVar.j2);
                    }
                    pvbVar.j2 = null;
                }
                pvbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!pvbVar.r1.b()) {
                    pvbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
