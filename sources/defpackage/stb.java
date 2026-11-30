package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class stb extends AnimatorListenerAdapter {
    public final byte a;
    public final nub b;

    public stb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nubVar.z0.invalidate();
                nubVar.y0[1].setVisibility(8);
                nubVar.e2 = null;
                return;
            case 1:
                nubVar.D0 = null;
                return;
            case 2:
                if (nubVar.F0.getTag() == null) {
                    nubVar.F0.setVisibility(4);
                }
                nubVar.J0 = null;
                return;
            case 3:
                if (nubVar.G0.getTag() == null) {
                    nubVar.G0.setVisibility(4);
                }
                nubVar.K0 = null;
                return;
            case 4:
                ih1 ih1Var = nubVar.j2;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) nubVar.j2.getParent()).removeView(nubVar.j2);
                    }
                    nubVar.j2 = null;
                }
                nubVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!nubVar.r1.a()) {
                    nubVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
