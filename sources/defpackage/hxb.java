package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class hxb extends AnimatorListenerAdapter {
    public final byte a;
    public final cyb b;

    public hxb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cyb cybVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                cybVar.z0.invalidate();
                cybVar.y0[1].setVisibility(8);
                cybVar.e2 = null;
                return;
            case 1:
                cybVar.D0 = null;
                return;
            case 2:
                if (cybVar.F0.getTag() == null) {
                    cybVar.F0.setVisibility(4);
                }
                cybVar.J0 = null;
                return;
            case 3:
                if (cybVar.G0.getTag() == null) {
                    cybVar.G0.setVisibility(4);
                }
                cybVar.K0 = null;
                return;
            case 4:
                hi1 hi1Var = cybVar.j2;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) cybVar.j2.getParent()).removeView(cybVar.j2);
                    }
                    cybVar.j2 = null;
                }
                cybVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!cybVar.r1.b()) {
                    cybVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
