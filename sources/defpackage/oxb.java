package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class oxb extends AnimatorListenerAdapter {
    public final byte a;
    public final jyb b;

    public oxb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jyb jybVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jybVar.z0.invalidate();
                jybVar.y0[1].setVisibility(8);
                jybVar.e2 = null;
                return;
            case 1:
                jybVar.D0 = null;
                return;
            case 2:
                if (jybVar.F0.getTag() == null) {
                    jybVar.F0.setVisibility(4);
                }
                jybVar.J0 = null;
                return;
            case 3:
                if (jybVar.G0.getTag() == null) {
                    jybVar.G0.setVisibility(4);
                }
                jybVar.K0 = null;
                return;
            case 4:
                ni1 ni1Var = jybVar.j2;
                if (ni1Var != null) {
                    if (ni1Var.getParent() != null) {
                        ((ViewGroup) jybVar.j2.getParent()).removeView(jybVar.j2);
                    }
                    jybVar.j2 = null;
                }
                jybVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!jybVar.r1.b()) {
                    jybVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
