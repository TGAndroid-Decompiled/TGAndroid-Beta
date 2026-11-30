package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ksb extends AnimatorListenerAdapter {
    public final byte a;
    public final ftb b;

    public ksb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ftb ftbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ftbVar.z0.invalidate();
                ftbVar.y0[1].setVisibility(8);
                ftbVar.e2 = null;
                return;
            case 1:
                ftbVar.D0 = null;
                return;
            case 2:
                if (ftbVar.F0.getTag() == null) {
                    ftbVar.F0.setVisibility(4);
                }
                ftbVar.J0 = null;
                return;
            case 3:
                if (ftbVar.G0.getTag() == null) {
                    ftbVar.G0.setVisibility(4);
                }
                ftbVar.K0 = null;
                return;
            case 4:
                ih1 ih1Var = ftbVar.j2;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) ftbVar.j2.getParent()).removeView(ftbVar.j2);
                    }
                    ftbVar.j2 = null;
                }
                ftbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!ftbVar.r1.a()) {
                    ftbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
