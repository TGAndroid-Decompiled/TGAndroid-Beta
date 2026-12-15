package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class f0c extends AnimatorListenerAdapter {
    public final byte a;
    public final a1c b;

    public f0c(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a1c a1cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                a1cVar.z0.invalidate();
                a1cVar.y0[1].setVisibility(8);
                a1cVar.e2 = null;
                return;
            case 1:
                a1cVar.D0 = null;
                return;
            case 2:
                if (a1cVar.F0.getTag() == null) {
                    a1cVar.F0.setVisibility(4);
                }
                a1cVar.J0 = null;
                return;
            case 3:
                if (a1cVar.G0.getTag() == null) {
                    a1cVar.G0.setVisibility(4);
                }
                a1cVar.K0 = null;
                return;
            case 4:
                si1 si1Var = a1cVar.j2;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) a1cVar.j2.getParent()).removeView(a1cVar.j2);
                    }
                    a1cVar.j2 = null;
                }
                a1cVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!a1cVar.r1.a()) {
                    a1cVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
