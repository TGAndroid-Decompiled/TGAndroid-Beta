package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class eyb extends AnimatorListenerAdapter {
    public final byte a;
    public final zyb b;

    public eyb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zybVar.z0.invalidate();
                zybVar.y0[1].setVisibility(8);
                zybVar.e2 = null;
                return;
            case 1:
                zybVar.D0 = null;
                return;
            case 2:
                if (zybVar.F0.getTag() == null) {
                    zybVar.F0.setVisibility(4);
                }
                zybVar.J0 = null;
                return;
            case 3:
                if (zybVar.G0.getTag() == null) {
                    zybVar.G0.setVisibility(4);
                }
                zybVar.K0 = null;
                return;
            case 4:
                pi1 pi1Var = zybVar.j2;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) zybVar.j2.getParent()).removeView(zybVar.j2);
                    }
                    zybVar.j2 = null;
                }
                zybVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!zybVar.r1.b()) {
                    zybVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
