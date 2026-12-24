package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class p2c extends AnimatorListenerAdapter {
    public final byte a;
    public final k3c b;

    public p2c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k3c k3cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                k3cVar.z0.invalidate();
                k3cVar.y0[1].setVisibility(8);
                k3cVar.e2 = null;
                return;
            case 1:
                k3cVar.D0 = null;
                return;
            case 2:
                if (k3cVar.F0.getTag() == null) {
                    k3cVar.F0.setVisibility(4);
                }
                k3cVar.J0 = null;
                return;
            case 3:
                if (k3cVar.G0.getTag() == null) {
                    k3cVar.G0.setVisibility(4);
                }
                k3cVar.K0 = null;
                return;
            case 4:
                pi1 pi1Var = k3cVar.j2;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) k3cVar.j2.getParent()).removeView(k3cVar.j2);
                    }
                    k3cVar.j2 = null;
                }
                k3cVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!k3cVar.r1.a()) {
                    k3cVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
