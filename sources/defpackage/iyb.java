package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class iyb extends AnimatorListenerAdapter {
    public final byte a;
    public final dzb b;

    public iyb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dzb dzbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dzbVar.z0.invalidate();
                dzbVar.y0[1].setVisibility(8);
                dzbVar.e2 = null;
                return;
            case 1:
                dzbVar.D0 = null;
                return;
            case 2:
                if (dzbVar.F0.getTag() == null) {
                    dzbVar.F0.setVisibility(4);
                }
                dzbVar.J0 = null;
                return;
            case 3:
                if (dzbVar.G0.getTag() == null) {
                    dzbVar.G0.setVisibility(4);
                }
                dzbVar.K0 = null;
                return;
            case 4:
                ri1 ri1Var = dzbVar.j2;
                if (ri1Var != null) {
                    if (ri1Var.getParent() != null) {
                        ((ViewGroup) dzbVar.j2.getParent()).removeView(dzbVar.j2);
                    }
                    dzbVar.j2 = null;
                }
                dzbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!dzbVar.r1.b()) {
                    dzbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
