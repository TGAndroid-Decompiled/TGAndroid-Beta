package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class uzb extends AnimatorListenerAdapter {
    public final byte a;
    public final p0c b;

    public uzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p0c p0cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                p0cVar.z0.invalidate();
                p0cVar.y0[1].setVisibility(8);
                p0cVar.e2 = null;
                return;
            case 1:
                p0cVar.D0 = null;
                return;
            case 2:
                if (p0cVar.F0.getTag() == null) {
                    p0cVar.F0.setVisibility(4);
                }
                p0cVar.J0 = null;
                return;
            case 3:
                if (p0cVar.G0.getTag() == null) {
                    p0cVar.G0.setVisibility(4);
                }
                p0cVar.K0 = null;
                return;
            case 4:
                si1 si1Var = p0cVar.j2;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) p0cVar.j2.getParent()).removeView(p0cVar.j2);
                    }
                    p0cVar.j2 = null;
                }
                p0cVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!p0cVar.r1.a()) {
                    p0cVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
